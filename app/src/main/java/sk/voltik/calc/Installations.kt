package sk.voltik.calc

import sk.voltik.core.Num
import kotlin.math.sqrt

/** Kalkulačky 1.5 Elektroinštalácie. Hodnoty z noriem sú orientačné; záväzné je platné znenie STN. */
object Installations {
    private const val SQRT3 = 1.7320508075688772
    val breakers = listOf(6, 10, 13, 16, 20, 25, 32, 40, 50, 63, 80, 100, 125)
    val systems = listOf("1f 230 V", "3f 400 V")

    fun nextBreaker(i: Double): Int? = breakers.firstOrNull { it >= i }

    private fun current(p: Double, system: Int, cos: Double) = if (system == 0) p / (230 * cos) else p / (SQRT3 * 400 * cos)

    private fun cosField() = Field("cos", "Účinník cos φ", default = "1", hint = "Odporová záťaž 1, motor približne 0,8")

    val breakerFromPower = calc(
        "prud-istic", "Prúd z výkonu a istič", "Prúd odoberaný spotrebičom a najbližší vyšší istič.", "I = P / (U · cos φ)\n3f: I = P / (√3 · U · cos φ)",
        "prúd výkon istič spotrebič 1f 3f",
        listOf(Field("sys", "Sústava", options = systems), Field("P", "Činný výkon P", "W"), cosField()),
    ) { v ->
        val sys = v.choice("sys"); val p = v.positive("P", "Výkon"); val cos = v.positive("cos", "cos φ")
        if (cos > 1) throw CalcException("cos φ môže byť najviac 1.")
        val i = current(p, sys, cos)
        val st = if (sys == 0) step("I = P / (U · cos φ)", "${eng(p, "W")} / (230 V · ${plain(cos)})", eng(i, "A"))
        else step("I = P / (√3 · U · cos φ)", "${eng(p, "W")} / (1,732 · 400 V · ${plain(cos)})", eng(i, "A"))
        Result(listOf(Output("Prúd I", eng(i, "A"), true), Output("Najbližší istič", nextBreaker(i)?.let { "$it A" } ?: "nad 125 A")),
            listOf(st), notes = listOf("Istič musí chrániť aj kábel: skontroluj IB ≤ In ≤ Iz.", "Pre motory a zdroje so zapínacím prúdom zvoľ charakteristiku C alebo D."))
    }

    /** IEC/STN 33 2000-5-52, tab. B.52.2 a B.52.4: Cu, izolácia PVC, 70 °C, okolie 30 °C. */
    val sizes = listOf(1.5, 2.5, 4.0, 6.0, 10.0, 16.0, 25.0, 35.0, 50.0, 70.0, 95.0, 120.0)
    val methods = listOf("A1 – v rúrke v tepelne izolačnej stene", "A2 – kábel v rúrke v izolačnej stene", "B1 – vodiče v rúrke na stene",
        "B2 – kábel v rúrke na stene", "C – kábel priamo na stene / pod omietkou")
    val ampacity2 = listOf(
        listOf(14.5, 19.5, 26.0, 34.0, 46.0, 61.0, 80.0, 99.0, 119.0, 151.0, 182.0, 210.0),
        listOf(14.0, 18.5, 25.0, 32.0, 43.0, 57.0, 75.0, 92.0, 110.0, 139.0, 167.0, 192.0),
        listOf(17.5, 24.0, 32.0, 41.0, 57.0, 76.0, 101.0, 125.0, 151.0, 192.0, 232.0, 269.0),
        listOf(16.5, 23.0, 30.0, 38.0, 52.0, 69.0, 90.0, 111.0, 133.0, 168.0, 201.0, 232.0),
        listOf(19.5, 27.0, 36.0, 46.0, 63.0, 85.0, 112.0, 138.0, 168.0, 213.0, 258.0, 299.0),
    )
    val ampacity3 = listOf(
        listOf(13.5, 18.0, 24.0, 31.0, 42.0, 56.0, 73.0, 89.0, 108.0, 136.0, 164.0, 188.0),
        listOf(13.0, 17.5, 23.0, 29.0, 39.0, 52.0, 68.0, 83.0, 99.0, 125.0, 150.0, 172.0),
        listOf(15.5, 21.0, 28.0, 36.0, 50.0, 68.0, 89.0, 110.0, 134.0, 171.0, 207.0, 239.0),
        listOf(15.0, 20.0, 27.0, 34.0, 46.0, 62.0, 80.0, 99.0, 118.0, 149.0, 179.0, 206.0),
        listOf(17.5, 24.0, 32.0, 41.0, 57.0, 76.0, 96.0, 119.0, 144.0, 184.0, 223.0, 259.0),
    )

    /** Tab. B.52.14, PVC, uloženie vo vzduchu. */
    val tempFactors = listOf(10 to 1.22, 15 to 1.17, 20 to 1.12, 25 to 1.06, 30 to 1.00, 35 to 0.94, 40 to 0.87, 45 to 0.79, 50 to 0.71, 55 to 0.61, 60 to 0.50)

    fun tempFactor(t: Double): Double = tempFactors.firstOrNull { it.first >= t }?.second
        ?: throw CalcException("Teplota okolia nad 60 °C nie je pre PVC v tabuľke.")

    val crossSection = calc(
        "prierez", "Prierez vodiča podľa prúdu", "Najmenší prierez medeného vodiča s izoláciou PVC podľa spôsobu uloženia a teploty okolia.",
        "Iz = Iz,tab · k_ϑ ≥ In", "prierez vodiča zaťažiteľnosť uloženie kábel",
        listOf(Field("I", "Istič In (alebo prúd IB)", "A"), Field("met", "Spôsob uloženia", options = methods, default = "4"),
            Field("n", "Zaťažené vodiče", options = listOf("2 (1f)", "3 (3f)")), Field("t", "Teplota okolia", "°C", default = "30")),
    ) { v ->
        val i = v.positive("I", "Prúd"); val met = v.choice("met"); val table = if (v.choice("n") == 0) ampacity2 else ampacity3
        val k = tempFactor(v.num("t"))
        val idx = table[met].indexOfFirst { it * k >= i }
        if (idx < 0) throw CalcException("Prúd je nad rozsahom tabuľky (120 mm²).")
        val iz = table[met][idx] * k
        Result(listOf(Output("Najmenší prierez Cu", "${plain(sizes[idx])} mm²", true), Output("Zaťažiteľnosť Iz", plain(iz, "A", 3))),
            listOf("Koeficient teploty k_ϑ = ${plain(k)}", step("Iz = Iz,tab · k_ϑ", "${plain(table[met][idx], "A")} · ${plain(k)}", plain(iz, "A", 3)), "Iz ≥ ${plain(i, "A")} → vyhovuje"),
            notes = listOf("Bez korekcie na súbeh viacerých okruhov. Pre súbeh vynásob Iz koeficientom zo STN 33 2000-5-52.",
                "Skontroluj aj úbytok napätia a samočinné odpojenie."))
    }

    /** Príloha G STN 33 2000-5-52: ρ pri prevádzkovej teplote. */
    val rhoOperating = listOf("Meď (Cu)" to 0.0225, "Hliník (Al)" to 0.036)

    val voltageDrop = calc(
        "ubytok", "Úbytok napätia na vedení", "Úbytok napätia s kontrolou limitu 3 % (osvetlenie) a 5 % (ostatné).",
        "1f: ΔU = 2 · l · I · ρ · cos φ / S\n3f: ΔU = √3 · l · I · ρ · cos φ / S", "úbytok napätia vedenie dĺžka prierez",
        listOf(Field("sys", "Sústava", options = systems), Field("m", "Materiál", options = rhoOperating.map { it.first }),
            Field("I", "Prúd I", "A"), Field("l", "Dĺžka vedenia l", "m"), Field("S", "Prierez S", "mm²"), cosField()),
    ) { v ->
        val sys = v.choice("sys"); val (name, rho) = rhoOperating[v.choice("m")]
        val i = v.positive("I", "Prúd"); val l = v.positive("l", "Dĺžka"); val s = v.positive("S", "Prierez"); val cos = v.positive("cos", "cos φ")
        val un = if (sys == 0) 230.0 else 400.0
        val k = if (sys == 0) 2.0 else SQRT3
        val du = k * l * i * rho * cos / s; val pct = du / un * 100
        val f = if (sys == 0) "ΔU = 2 · l · I · ρ · cos φ / S" else "ΔU = √3 · l · I · ρ · cos φ / S"
        Result(listOf(Output("Úbytok ΔU", plain(du, "V", 3), true), Output("Úbytok v %", Num.percent(pct), true),
            Output("Napätie na konci", plain(un - du, "V", 4)),
            Output("Osvetlenie (≤ 3 %)", if (pct <= 3) "vyhovuje" else "nevyhovuje"), Output("Ostatné (≤ 5 %)", if (pct <= 5) "vyhovuje" else "nevyhovuje")),
            listOf("$name: ρ = ${plain(rho, "Ω·mm²/m")} (pri prevádzkovej teplote)",
                step(f, "${plain(k)} · ${plain(l, "m")} · ${plain(i, "A")} · ${plain(rho)} · ${plain(cos)} / ${plain(s, "mm²")}", plain(du, "V", 3)),
                step("ΔU % = ΔU / U · 100", "${plain(du, "V", 3)} / ${plain(un, "V")} · 100", Num.percent(pct))),
            ok = pct <= 5,
            notes = listOf("Reaktancia vedenia je zanedbaná (presné pre prierezy do cca 16 mm²)."))
    }

    val neutralCurrent = calc(
        "prud-n", "Prúd v nulovom vodiči", "Prúd v N pri nesúmernom odporovom zaťažení fáz.", "I_N = √(I₁² + I₂² + I₃² − I₁I₂ − I₂I₃ − I₃I₁)", "nulový vodič nesúmerné zaťaženie",
        listOf(Field("a", "Prúd L1", "A"), Field("b", "Prúd L2", "A"), Field("c", "Prúd L3", "A")),
    ) { v ->
        val a = v.num("a"); val b = v.num("b"); val c = v.num("c")
        if (a < 0 || b < 0 || c < 0) throw CalcException("Prúdy nemôžu byť záporné.")
        val n = sqrt(maxOf(0.0, a * a + b * b + c * c - a * b - b * c - c * a))
        Result(listOf(Output("Prúd v N", plain(n, "A", 3), true)),
            listOf(step("I_N = √(I₁² + I₂² + I₃² − I₁I₂ − I₂I₃ − I₃I₁)", "√(${plain(a)}² + ${plain(b)}² + ${plain(c)}² − …)", plain(n, "A", 3))),
            notes = listOf("Platí pre rovnaký účinník vo fázach. Pri nelineárnych záťažiach (3. harmonická) môže byť prúd v N väčší."))
    }

    val protectionCheck = calc(
        "kontrola-istenia", "Kontrola istenia vedenia", "Podmienky ochrany vedenia pred preťažením.", "IB ≤ In ≤ Iz\nI₂ ≤ 1,45 · Iz",
        "istenie preťaženie ib in iz",
        listOf(Field("IB", "Prevádzkový prúd IB", "A"), Field("In", "Menovitý prúd ističa In", "A"), Field("Iz", "Zaťažiteľnosť vedenia Iz", "A")),
    ) { v ->
        val ib = v.positive("IB"); val inn = v.positive("In"); val iz = v.positive("Iz")
        val i2 = 1.45 * inn
        val c1 = ib <= inn && inn <= iz; val c2 = i2 <= 1.45 * iz
        Result(listOf(Output("IB ≤ In ≤ Iz", if (c1) "splnené" else "nesplnené", true), Output("I₂ ≤ 1,45 · Iz", if (c2) "splnené" else "nesplnené")),
            listOf("${plain(ib, "A")} ≤ ${plain(inn, "A")} ≤ ${plain(iz, "A")}",
                step("I₂ = 1,45 · In", "1,45 · ${plain(inn, "A")}", plain(i2, "A")), "1,45 · Iz = ${plain(1.45 * iz, "A")}"),
            ok = c1 && c2, notes = listOf("I₂ = 1,45 · In platí pre ističe podľa STN EN 60898-1."))
    }

    val tripCharacteristics = listOf("B" to (3 to 5), "C" to (5 to 10), "D" to (10 to 20))

    val breakerTrip = calc(
        "charakteristika", "Ističe B, C, D: okamžité vypnutie", "Prúd, pri ktorom istič vypne elektromagnetickou spúšťou.", "Ia = k · In (B 5×, C 10×, D 20×)",
        "istič charakteristika b c d okamžité vypnutie ia",
        listOf(Field("In", "Menovitý prúd In", "A"), Field("ch", "Charakteristika", options = tripCharacteristics.map { it.first })),
    ) { v ->
        val inn = v.positive("In"); val (name, k) = tripCharacteristics[v.choice("ch")]
        val ia = k.second * inn
        Result(listOf(Output("Istý okamžitý vypínací prúd Ia", plain(ia, "A"), true), Output("Pásmo okamžitého vypnutia", "${plain(k.first * inn)} až ${plain(ia, "A")}"),
            Output("Najväčšia Zs pri U₀ = 230 V", eng(230 / ia, "Ω"))),
            listOf(step("Ia = ${k.second} · In", "${k.second} · ${plain(inn, "A")}", plain(ia, "A")), step("Zs ≤ U₀ / Ia", "230 V / ${plain(ia, "A")}", eng(230 / ia, "Ω"))),
            notes = listOf("Charakteristika $name vypína okamžite v pásme ${k.first}× až ${k.second}× In."))
    }

    val motor = calc(
        "motor", "Asynchrónny motor: prúd a istenie", "Menovitý a záberový prúd trojfázového motora.", "In = P / (√3 · U · cos φ · η)", "motor prúd záberový istenie asynchrónny",
        listOf(Field("P", "Výkon na hriadeli P", "W"), Field("U", "Napätie siete", "V", default = "400"), Field("cos", "Účinník cos φ", default = "0,82"),
            Field("eta", "Účinnosť η", "%", default = "85"), Field("k", "Záberový prúd Iz/In", default = "6")),
    ) { v ->
        val p = v.positive("P", "Výkon"); val u = v.positive("U", "Napätie"); val cos = v.positive("cos", "cos φ"); val eta = v.positive("eta", "η") / 100
        val k = v.positive("k")
        if (cos > 1 || eta > 1) throw CalcException("cos φ a η môžu byť najviac 1 (100 %).")
        val i = p / (SQRT3 * u * cos * eta)
        Result(listOf(Output("Menovitý prúd In", plain(i, "A", 3), true), Output("Záberový prúd", plain(k * i, "A", 3)),
            Output("Príkon P₁", eng(p / eta, "W")), Output("Istič (charakteristika D, príp. C)", nextBreaker(i)?.let { "$it A" } ?: "nad 125 A")),
            listOf(step("In = P / (√3 · U · cos φ · η)", "${eng(p, "W")} / (1,732 · ${plain(u, "V")} · ${plain(cos)} · ${plain(eta)})", plain(i, "A", 3)),
                step("Iz = k · In", "${plain(k)} · ${plain(i, "A", 3)}", plain(k * i, "A", 3))),
            notes = listOf("Motor chráni pred preťažením nadprúdové relé alebo motorový spúšťač nastavený na In."))
    }

    val motorConnection = calc(
        "motor-y-d", "Zapojenie motora do hviezdy alebo trojuholníka", "Podľa štítka motora a napätia siete 3 × 400 V.", "Vinutie musí dostať napätie, na ktoré je navrhnuté.",
        "motor hviezda trojuholník štítok svorkovnica",
        listOf(Field("n", "Napätie na štítku", options = listOf("230/400 V (Δ/Y)", "400/690 V (Δ/Y)"))),
    ) { v ->
        if (v.choice("n") == 0) Result(listOf(Output("Zapojenie v sieti 3 × 400 V", "hviezda (Y)", true), Output("Rozbeh Y/Δ", "nie je možný")),
            listOf("Vinutie je na 230 V. Pri Y dostane 400 V / √3 = 230 V."), notes = listOf("Mostíky na svorkovnici: U2–V2–W2 spojené."))
        else Result(listOf(Output("Zapojenie v sieti 3 × 400 V", "trojuholník (Δ)", true), Output("Rozbeh Y/Δ", "možný")),
            listOf("Vinutie je na 400 V. Pri Δ dostane priamo združené napätie 400 V."), notes = listOf("Mostíky na svorkovnici: U1–W2, V1–U2, W1–V2."))
    }

    val energyCost = calc(
        "spotreba", "Spotreba energie a cena", "Koľko spotrebič minie za deň, mesiac a rok.", "W = P · t\ncena = W · sadzba", "spotreba energia cena kwh elektrina",
        listOf(Field("P", "Výkon P", "W"), Field("h", "Prevádzka denne", "h"), Field("c", "Cena", "€/kWh", default = "0,20")),
    ) { v ->
        val p = v.positive("P", "Výkon"); val h = v.positive("h", "Čas"); val c = v.num("c")
        if (h > 24) throw CalcException("Deň má najviac 24 hodín.")
        val day = p * h / 1000
        Result(listOf(Output("Za deň", "${plain(day, "kWh")} · ${plain(day * c, "€", 3)}", true), Output("Za mesiac (30 dní)", "${plain(day * 30, "kWh")} · ${plain(day * 30 * c, "€")}"),
            Output("Za rok", "${plain(day * 365, "kWh")} · ${plain(day * 365 * c, "€")}")),
            listOf(step("W = P · t", "${eng(p, "W")} · ${plain(h, "h")}", plain(day, "kWh")), step("cena = W · sadzba", "${plain(day, "kWh")} · ${plain(c, "€/kWh")}", plain(day * c, "€", 3))))
    }

    val tripTime = calc(
        "vypinaci-cas", "Najdlhší dovolený vypínací čas", "Samočinné odpojenie napájania podľa STN 33 2000-4-41, tab. 41.1.", "TN: 0,4 s · TT: 0,2 s (230 V, koncový obvod)",
        "vypínací čas samočinné odpojenie tn tt",
        listOf(Field("s", "Sústava", options = listOf("TN", "TT")), Field("u", "Napätie U₀", options = listOf("50–120 V", "120–230 V", "230–400 V", "nad 400 V"), default = "1"),
            Field("o", "Obvod", options = listOf("koncový do 32 A", "rozvodný alebo nad 32 A"))),
    ) { v ->
        val tn = v.choice("s") == 0
        val t = if (v.choice("o") == 1) (if (tn) 5.0 else 1.0) else (if (tn) listOf(0.8, 0.4, 0.2, 0.1) else listOf(0.3, 0.2, 0.07, 0.04))[v.choice("u")]
        Result(listOf(Output("Najdlhší vypínací čas", plain(t, "s"), true)),
            notes = listOf("Hodnoty pre striedavé napätie. V sieti TT môžu byť dlhšie časy, ak odpojenie zabezpečí nadprúdový prístroj a pospájanie spĺňa podmienky normy."))
    }

    val torque = Calculator(
        "moment", "Krútiaci moment a otáčky", "Moment z výkonu a otáčok; synchrónne otáčky a sklz.", "M = 9550 · P / n\nn_s = 60 · f / p", listOf(
            Mode("Moment", listOf(Field("P", "Výkon P", "kW"), Field("n", "Otáčky n", "min⁻¹"))) { v ->
                val p = v.positive("P", "Výkon"); val n = v.positive("n", "Otáčky"); val m = 9550 * p / n
                Result(listOf(Output("Krútiaci moment M", plain(m, "N·m"), true)), listOf(step("M = 9550 · P / n", "9550 · ${plain(p, "kW")} / ${plain(n, "min⁻¹")}", plain(m, "N·m"))))
            },
            Mode("Otáčky a sklz", listOf(Field("f", "Frekvencia f", "Hz", default = "50"), Field("p", "Počet pólových dvojíc p", default = "2"),
                Field("n", "Skutočné otáčky n", "min⁻¹", optional = true))) { v ->
                val f = v.positive("f", "Frekvencia"); val p = v.positive("p", "p"); val ns = 60 * f / p; val n = v.opt("n")
                val out = mutableListOf(Output("Synchrónne otáčky n_s", plain(ns, "min⁻¹"), true))
                val steps = mutableListOf(step("n_s = 60 · f / p", "60 · ${plain(f, "Hz")} / ${plain(p)}", plain(ns, "min⁻¹")))
                if (n != null) {
                    val s = (ns - n) / ns
                    out += Output("Sklz s", Num.percent(s * 100)); steps += step("s = (n_s − n) / n_s", "(${plain(ns)} − ${plain(n)}) / ${plain(ns)}", Num.percent(s * 100))
                }
                Result(out, steps)
            },
        ), "krútiaci moment otáčky sklz motor pólové dvojice",
    )

    val all = listOf(breakerFromPower, crossSection, voltageDrop, neutralCurrent, protectionCheck, breakerTrip, motor, motorConnection, energyCost, tripTime, torque)
}
