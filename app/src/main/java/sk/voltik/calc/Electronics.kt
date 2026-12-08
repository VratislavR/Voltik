package sk.voltik.calc

import sk.voltik.core.ESeries
import sk.voltik.core.Num
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.sqrt

/** Elektronika: obvody RC/RL, LED, zosilňovače, stabilizátory, časovače, chladenie, DPS. */
object Electronics {
    private const val TWO_PI = 2 * PI

    val reactance = Calculator(
        "reaktancia", "Reaktancia a rezonancia", "Kapacitná a indukčná reaktancia pri danej frekvencii, rezonančná frekvencia LC.",
        "X_C = 1 / (2π · f · C)\nX_L = 2π · f · L\nf₀ = 1 / (2π · √(L · C))", listOf(
            Mode("Kondenzátor X_C", listOf(Field("C", "Kapacita C", "F"), Field("f", "Frekvencia f", "Hz"))) { v ->
                val c = v.positive("C", "Kapacita"); val f = v.positive("f", "Frekvencia"); val x = 1 / (TWO_PI * f * c)
                Result(listOf(Output("Reaktancia X_C", eng(x, "Ω"), true)), listOf(step("X_C = 1 / (2π · f · C)", "1 / (2π · ${eng(f, "Hz")} · ${eng(c, "F")})", eng(x, "Ω"))))
            },
            Mode("Cievka X_L", listOf(Field("L", "Indukčnosť L", "H"), Field("f", "Frekvencia f", "Hz"))) { v ->
                val l = v.positive("L", "Indukčnosť"); val f = v.positive("f", "Frekvencia"); val x = TWO_PI * f * l
                Result(listOf(Output("Reaktancia X_L", eng(x, "Ω"), true)), listOf(step("X_L = 2π · f · L", "2π · ${eng(f, "Hz")} · ${eng(l, "H")}", eng(x, "Ω"))))
            },
            Mode("Rezonancia LC", listOf(Field("L", "Indukčnosť L", "H"), Field("C", "Kapacita C", "F"))) { v ->
                val l = v.positive("L", "Indukčnosť"); val c = v.positive("C", "Kapacita"); val f0 = 1 / (TWO_PI * sqrt(l * c))
                Result(listOf(Output("Rezonančná frekvencia f₀", eng(f0, "Hz"), true), Output("X_L = X_C pri f₀", eng(TWO_PI * f0 * l, "Ω")),
                    Output("Charakteristická impedancia √(L/C)", eng(sqrt(l / c), "Ω"))),
                    listOf(step("f₀ = 1 / (2π · √(L · C))", "1 / (2π · √(${eng(l, "H")} · ${eng(c, "F")}))", eng(f0, "Hz"))))
            },
        ), "reaktancia rezonancia xc xl kondenzátor cievka frekvencia lc obvod",
    )

    /** Útlm článku 1. rádu pri frekvencii f. */
    fun filterGain(f: Double, fc: Double, lowPass: Boolean): Double {
        val x = f / fc
        return if (lowPass) 1 / sqrt(1 + x * x) else x / sqrt(1 + x * x)
    }

    private fun filterMode(label: String, rc: Boolean, lowPass: Boolean): Mode {
        val (series, shunt) = when {
            rc && lowPass -> "R" to "C"; rc -> "C" to "R"; lowPass -> "L" to "R"; else -> "R" to "L"
        }
        fun sym(id: String) = when (id) { "C" -> Symbol.CAPACITOR; "L" -> Symbol.INDUCTOR; else -> Symbol.RESISTOR }
        val second = if (rc) Field("C", "Kapacita C", "F") else Field("L", "Indukčnosť L", "H")
        return Mode(label, listOf(Field("R", "Odpor R", "Ω"), second, Field("f", "Frekvencia signálu f", "Hz", optional = true, hint = "Nepovinné: útlm pri tejto frekvencii")),
            Schematics.filter(sym(series), series, sym(shunt), shunt)) { v ->
            val r = v.positive("R", "Odpor")
            val fc: Double; val st: String
            if (rc) { val c = v.positive("C", "Kapacita"); fc = 1 / (TWO_PI * r * c); st = step("f_c = 1 / (2π · R · C)", "1 / (2π · ${eng(r, "Ω")} · ${eng(c, "F")})", eng(fc, "Hz")) }
            else { val l = v.positive("L", "Indukčnosť"); fc = r / (TWO_PI * l); st = step("f_c = R / (2π · L)", "${eng(r, "Ω")} / (2π · ${eng(l, "H")})", eng(fc, "Hz")) }
            val out = mutableListOf(Output("Medzná frekvencia f_c", eng(fc, "Hz"), true, "fc"), Output("Časová konštanta τ", eng(1 / (TWO_PI * fc), "s")))
            v.opt("f")?.let { f ->
                if (f <= 0) throw CalcException("Frekvencia musí byť väčšia ako 0.")
                val g = filterGain(f, fc, lowPass)
                out += Output("Prenos pri ${eng(f, "Hz")}", "${plain(g)} (${plain(20 * log10(g), "dB")})")
            }
            Result(out, listOf(st), notes = listOf("Pri f_c je útlm −3 dB (napätie klesne na 70,7 %) a fázový posun 45°.", "Ďaleko od f_c sa sklon blíži 20 dB na dekádu."))
        }
    }

    val filters = Calculator(
        "filtre", "Filtre RC a RL", "Medzná frekvencia dolného a horného priepustu 1. rádu, útlm pri zvolenej frekvencii.",
        "RC: f_c = 1 / (2π · R · C)\nRL: f_c = R / (2π · L)", listOf(
            filterMode("RC dolný priepust", rc = true, lowPass = true), filterMode("RC horný priepust", rc = true, lowPass = false),
            filterMode("RL dolný priepust", rc = false, lowPass = true), filterMode("RL horný priepust", rc = false, lowPass = false),
        ), "filter dolný horný priepust medzná frekvencia rc rl útlm db",
    )

    private fun rcMode(label: String, charging: Boolean) = Mode(
        label, listOf(Field("U", "Napätie zdroja U", "V"), Field("R", "Odpor R", "Ω"), Field("C", "Kapacita C", "F"),
            Field("t", "Čas t", "s", optional = true, hint = "Nepovinné: napätie a prúd v čase t")),
        Schematics.sourceRAnd(Symbol.CAPACITOR, "C"),
    ) { v ->
        val u = v.positive("U", "Napätie"); val r = v.positive("R", "Odpor"); val c = v.positive("C", "Kapacita"); val tau = r * c
        val out = mutableListOf(Output("Časová konštanta τ", eng(tau, "s"), true), Output("Prakticky nabitý / vybitý (5τ)", eng(5 * tau, "s")),
            Output("Max. prúd I₀ = U / R", eng(u / r, "A")), Output("Náboj Q = C · U", eng(c * u, "C")), Output("Energia W = ½ · C · U²", eng(c * u * u / 2, "J")))
        val steps = mutableListOf(step("τ = R · C", "${eng(r, "Ω")} · ${eng(c, "F")}", eng(tau, "s")))
        v.opt("t")?.let { t ->
            if (t < 0) throw CalcException("Čas nemôže byť záporný.")
            val e = exp(-t / tau); val uc = if (charging) u * (1 - e) else u * e
            out.add(0, Output("Napätie u_C v čase ${eng(t, "s")}", eng(uc, "V"), true)); out += Output("Prúd i v čase ${eng(t, "s")}", eng(u / r * e, "A"))
            steps += if (charging) step("u_C = U · (1 − e^(−t/τ))", "${eng(u, "V")} · (1 − e^(−${plain(t / tau)}))", eng(uc, "V"))
            else step("u_C = U · e^(−t/τ)", "${eng(u, "V")} · e^(−${plain(t / tau)})", eng(uc, "V"))
        }
        Result(out, steps, notes = listOf("Za 1τ sa kondenzátor nabije na 63 %, za 5τ na 99 %."))
    }

    val rcCharge = Calculator(
        "nabijanie-kondenzatora", "Nabíjanie a vybíjanie kondenzátora", "Časová konštanta RC, napätie a prúd v čase t, náboj a energia.",
        "τ = R · C\nu_C = U · (1 − e^(−t/τ))", listOf(rcMode("Nabíjanie", true), rcMode("Vybíjanie", false)),
        "kondenzátor nabíjanie vybíjanie časová konštanta tau rc náboj",
    )

    /** (názov, typické napätie v priepustnom smere) */
    val ledColors = listOf("červená" to 2.0, "oranžová" to 2.1, "žltá" to 2.1, "zelená (klasická)" to 2.2, "zelená (výrazná)" to 3.2,
        "modrá" to 3.2, "biela" to 3.2, "UV" to 3.4, "infračervená" to 1.3)
    private val powerRatings = listOf(0.125, 0.25, 0.5, 1.0, 2.0, 5.0)

    val led = calc(
        "led-rezistor", "Predradný rezistor pre LED", "Odpor a výkon rezistora pre jednu alebo viac LED v sérii.",
        "R = (U − n · U_F) / I_F", "led dióda predradný rezistor svieti farba",
        listOf(Field("U", "Napätie zdroja U", "V"), Field("UF", "Napätie LED U_F", "V", optional = true, hint = "Prázdne = podľa farby"),
            Field("IF", "Prúd LED I_F", "A", default = "20m"), Field("farba", "Farba LED", options = ledColors.map { "${it.first} (${plain(it.second, "V")})" }),
            Field("n", "Počet LED v sérii", default = "1")),
        Schematics.sourceRAnd(Symbol.LED, "UF", "U_F"),
    ) { v ->
        val u = v.positive("U", "Napätie"); val i = v.positive("IF", "Prúd"); val n = v.positive("n", "Počet LED")
        if (n != floor(n)) throw CalcException("Počet LED musí byť celé číslo.")
        val uf = v.opt("UF") ?: ledColors[v.choice("farba")].second
        val rest = u - n * uf
        if (rest <= 0) throw CalcException("Napätie zdroja musí byť vyššie ako súčet napätí LED (${plain(n * uf, "V")}).")
        val r = rest / i
        // Vyššia hodnota z radu, aby prúd neprekročil zadaný.
        val e = ESeries.range("E24", 0, 6).first { it >= r * 0.999 }
        val iReal = rest / e; val p = iReal * iReal * e
        val rating = powerRatings.firstOrNull { it >= 2 * p }
        Result(listOf(Output("Odpor R", eng(r, "Ω"), true, "R"), Output("Rezistor z radu E24", eng(e, "Ω")), Output("Skutočný prúd", eng(iReal, "A")),
            Output("Výkon na rezistore", eng(p, "W")), Output("Odporúčaný rezistor", rating?.let { "${plain(it, "W")} a viac" } ?: "nad 5 W, zníž prúd"),
            Output("Výkon LED spolu", eng(n * uf * iReal, "W")), Output("Napätie jednej LED", eng(uf, "V"), key = "UF")),
            listOf(step("R = (U − n · U_F) / I_F", "(${eng(u, "V")} − ${plain(n)} · ${eng(uf, "V")}) / ${eng(i, "A")}", eng(r, "Ω"))),
            notes = listOf("Rezistor volíme aspoň na dvojnásobok strateného výkonu.", "LED zapoj vždy s predradným rezistorom alebo zdrojom prúdu."))
    }

    private fun gainOutputs(a: Double, uin: Double?, extra: String = ""): List<Output> = buildList {
        add(Output("Zosilnenie A", plain(a), true)); add(Output("Zosilnenie v dB", plain(20 * log10(abs(a)), "dB")))
        uin?.let { add(Output("Výstupné napätie U_výst$extra", eng(a * it, "V"), true)) }
    }

    val opAmp = Calculator(
        "operacny-zosilnovac", "Operačný zosilňovač", "Zosilnenie a výstupné napätie neinvertujúceho, invertujúceho a rozdielového zapojenia.",
        "neinvert.: A = 1 + R2 / R1\ninvert.: A = −R2 / R1", listOf(
            Mode("Neinvertujúci", listOf(Field("R1", "R1 (na zem)", "Ω"), Field("R2", "R2 (spätná väzba)", "Ω"), Field("U", "Vstupné napätie", "V", optional = true))) { v ->
                val r1 = v.positive("R1"); val r2 = v.positive("R2"); val a = 1 + r2 / r1
                Result(gainOutputs(a, v.opt("U")), listOf(step("A = 1 + R2 / R1", "1 + ${eng(r2, "Ω")} / ${eng(r1, "Ω")}", plain(a))),
                    notes = listOf("Výstup nemôže prekročiť napájacie napätie zosilňovača (bez rail-to-rail ešte o 1 až 2 V menej)."))
            },
            Mode("Invertujúci", listOf(Field("R1", "R1 (vstupný)", "Ω"), Field("R2", "R2 (spätná väzba)", "Ω"), Field("U", "Vstupné napätie", "V", optional = true))) { v ->
                val r1 = v.positive("R1"); val r2 = v.positive("R2"); val a = -r2 / r1
                Result(gainOutputs(a, v.opt("U")) + Output("Vstupný odpor", eng(r1, "Ω")), listOf(step("A = −R2 / R1", "−${eng(r2, "Ω")} / ${eng(r1, "Ω")}", plain(a))),
                    notes = listOf("Výstup má opačnú polaritu ako vstup."))
            },
            Mode("Rozdielový", listOf(Field("R1", "R1 = R3", "Ω"), Field("R2", "R2 = R4", "Ω"), Field("U1", "Napätie U₁ (na −)", "V", optional = true),
                Field("U2", "Napätie U₂ (na +)", "V", optional = true))) { v ->
                val r1 = v.positive("R1"); val r2 = v.positive("R2"); val a = r2 / r1
                val d = v.opt("U1")?.let { u1 -> v.opt("U2")?.let { u2 -> u2 - u1 } }
                Result(gainOutputs(a, d, " = A · (U₂ − U₁)"), listOf(step("A = R2 / R1", "${eng(r2, "Ω")} / ${eng(r1, "Ω")}", plain(a))),
                    notes = listOf("Platí pre R1 = R3 a R2 = R4. Nezhoda odporov zhoršuje potlačenie súhlasného signálu."))
            },
        ), "operačný zosilňovač opamp zosilnenie neinvertujúci invertujúci rozdielový",
    )

    private const val VREF_317 = 1.25
    private const val IADJ_317 = 50e-6

    val lm317 = Calculator(
        "lm317", "Nastaviteľný stabilizátor LM317", "Výstupné napätie z odporov, návrh R2 a zapojenie ako zdroj prúdu.",
        "U_výst = 1,25 V · (1 + R2 / R1) + I_ADJ · R2", listOf(
            Mode("Napätie z R1, R2", listOf(Field("R1", "R1 (OUT–ADJ)", "Ω", default = "240"), Field("R2", "R2 (ADJ–zem)", "Ω"))) { v ->
                val r1 = v.positive("R1"); val r2 = v.positive("R2"); val u = VREF_317 * (1 + r2 / r1) + IADJ_317 * r2
                Result(listOf(Output("Výstupné napätie", eng(u, "V"), true), Output("Min. vstupné napätie", eng(u + 3, "V"))),
                    listOf(step("U = 1,25 · (1 + R2 / R1) + I_ADJ · R2", "1,25 · (1 + ${eng(r2, "Ω")} / ${eng(r1, "Ω")}) + 50 µA · ${eng(r2, "Ω")}", eng(u, "V"))),
                    notes = listOf("Vstup musí byť aspoň o 3 V vyšší ako výstup.", "Strata na stabilizátore P = (U_vst − U_výst) · I; pri väčšom prúde treba chladič."))
            },
            Mode("Návrh R2", listOf(Field("U", "Požadované napätie", "V"), Field("R1", "R1 (OUT–ADJ)", "Ω", default = "240"))) { v ->
                val u = v.positive("U", "Napätie"); val r1 = v.positive("R1")
                if (u <= VREF_317) throw CalcException("LM317 dá najmenej 1,25 V.")
                val r2 = (u - VREF_317) / (VREF_317 / r1 + IADJ_317); val e = ESeries.nearest(r2, "E24")
                Result(listOf(Output("R2", eng(r2, "Ω"), true), Output("R2 z radu E24", eng(e, "Ω")),
                    Output("Napätie s R2 z E24", eng(VREF_317 * (1 + e / r1) + IADJ_317 * e, "V"))),
                    listOf(step("R2 = (U − 1,25) / (1,25 / R1 + I_ADJ)", "(${eng(u, "V")} − 1,25 V) / (1,25 V / ${eng(r1, "Ω")} + 50 µA)", eng(r2, "Ω"))))
            },
            Mode("Zdroj prúdu", listOf(Field("I", "Požadovaný prúd", "A"))) { v ->
                val i = v.positive("I", "Prúd"); val r = VREF_317 / i
                Result(listOf(Output("Odpor R", eng(r, "Ω"), true), Output("Rezistor z radu E24", eng(ESeries.nearest(r, "E24"), "Ω")), Output("Výkon na R", eng(VREF_317 * i, "W"))),
                    listOf(step("R = 1,25 V / I", "1,25 V / ${eng(i, "A")}", eng(r, "Ω"))), notes = listOf("Rezistor je medzi OUT a ADJ, záťaž sa pripája na ADJ. Vhodné napr. na nabíjanie alebo LED."))
            },
        ), "lm317 stabilizátor regulátor napätia prúdu nastaviteľný",
    )

    val ne555 = Calculator(
        "ne555", "Časovač NE555", "Frekvencia a strieda astabilného zapojenia, čas monostabilného zapojenia.",
        "astabilný: f = 1,44 / ((R1 + 2 · R2) · C)\nmonostabilný: t = 1,1 · R · C", listOf(
            Mode("Astabilný", listOf(Field("R1", "R1", "Ω"), Field("R2", "R2", "Ω"), Field("C", "C", "F"))) { v ->
                val r1 = v.positive("R1"); val r2 = v.positive("R2"); val c = v.positive("C")
                val th = ln(2.0) * (r1 + r2) * c; val tl = ln(2.0) * r2 * c; val f = 1 / (th + tl)
                Result(listOf(Output("Frekvencia f", eng(f, "Hz"), true), Output("Strieda", Num.percent(th / (th + tl) * 100)),
                    Output("Čas v stave H", eng(th, "s")), Output("Čas v stave L", eng(tl, "s")), Output("Perióda T", eng(th + tl, "s"))),
                    listOf(step("f = 1,44 / ((R1 + 2 · R2) · C)", "1,44 / ((${eng(r1, "Ω")} + 2 · ${eng(r2, "Ω")}) · ${eng(c, "F")})", eng(f, "Hz"))),
                    notes = listOf("Strieda je vždy nad 50 %. Menej dosiahneš diódou paralelne k R2.", "R1 voľ aspoň 1 kΩ."))
            },
            Mode("Monostabilný", listOf(Field("R", "R", "Ω"), Field("C", "C", "F"))) { v ->
                val r = v.positive("R"); val c = v.positive("C"); val t = 1.1 * r * c
                Result(listOf(Output("Dĺžka impulzu t", eng(t, "s"), true)), listOf(step("t = 1,1 · R · C", "1,1 · ${eng(r, "Ω")} · ${eng(c, "F")}", eng(t, "s"))))
            },
        ), "ne555 555 časovač astabilný monostabilný frekvencia strieda",
    )

    val heatsink = Calculator(
        "chladic", "Chladič a strata výkonu", "Potrebný tepelný odpor chladiča alebo teplota čipu pri danom chladiči.",
        "T_j = T_a + P · (R_th j-c + R_th c-s + R_th s-a)", listOf(
            Mode("Potrebný chladič", listOf(Field("P", "Stratový výkon P", "W"), Field("Tj", "Max. teplota čipu T_j", "°C", default = "125"),
                Field("Ta", "Teplota okolia T_a", "°C", default = "40"), Field("jc", "R_th j-c (z katalógu)", "K/W"), Field("cs", "R_th c-s (podložka, pasta)", "K/W", default = "0,5"))) { v ->
                val p = v.positive("P", "Výkon"); val tj = v.num("Tj"); val ta = v.num("Ta"); val jc = v.num("jc"); val cs = v.num("cs")
                if (tj <= ta) throw CalcException("Teplota čipu musí byť vyššia ako teplota okolia.")
                val sa = (tj - ta) / p - jc - cs
                if (sa <= 0) throw CalcException("Ani ideálny chladič nestačí. Zníž výkon alebo použi súčiastku s nižším R_th j-c.")
                Result(listOf(Output("Max. R_th chladiča", plain(sa, "K/W"), true), Output("Celkový tepelný odpor", plain((tj - ta) / p, "K/W"))),
                    listOf(step("R_th s-a = (T_j − T_a) / P − R_th j-c − R_th c-s", "(${plain(tj)} − ${plain(ta)}) / ${plain(p)} − ${plain(jc)} − ${plain(cs)}", plain(sa, "K/W"))),
                    notes = listOf("Zvoľ chladič s rovnakým alebo nižším tepelným odporom.", "Bez chladiča platí R_th j-a z katalógu."))
            },
            Mode("Teplota čipu", listOf(Field("P", "Stratový výkon P", "W"), Field("Ta", "Teplota okolia T_a", "°C", default = "40"),
                Field("jc", "R_th j-c", "K/W"), Field("cs", "R_th c-s", "K/W", default = "0,5"), Field("sa", "R_th chladiča", "K/W"))) { v ->
                val p = v.positive("P", "Výkon"); val ta = v.num("Ta"); val r = v.num("jc") + v.num("cs") + v.num("sa"); val tj = ta + p * r
                Result(listOf(Output("Teplota čipu T_j", plain(tj, "°C"), true), Output("Teplota puzdra", plain(ta + p * (v.num("cs") + v.num("sa")), "°C"))),
                    listOf(step("T_j = T_a + P · ΣR_th", "${plain(ta)} + ${plain(p)} · ${plain(r)}", plain(tj, "°C"))))
            },
        ), "chladič strata výkonu tepelný odpor teplota tranzistor stabilizátor",
    )

    val battery = calc(
        "zivotnost-baterie", "Výdrž batérie", "Ako dlho vydrží batéria pri trvalom alebo prerušovanom odbere.",
        "t = 0,85 · C / I_priemer", "batéria akumulátor výdrž životnosť mah odber spánok",
        listOf(Field("C", "Kapacita batérie", "mAh"), Field("Ia", "Odber v činnosti", "mA"), Field("d", "Podiel času v činnosti", "%", default = "100"),
            Field("Is", "Odber v spánku", "mA", optional = true, hint = "Nepovinné, napr. 0,01")),
    ) { v ->
        val c = v.positive("C", "Kapacita"); val ia = v.positive("Ia", "Odber"); val d = v.num("d")
        if (d <= 0 || d > 100) throw CalcException("Podiel času musí byť od 0 do 100 %.")
        val avg = ia * d / 100 + (v.opt("Is") ?: 0.0) * (1 - d / 100); val h = 0.85 * c / avg
        Result(listOf(Output("Výdrž", "${plain(h, "h")} (${plain(h / 24, "dní")})", true), Output("Priemerný odber", plain(avg, "mA"))),
            listOf(step("t = 0,85 · C / I", "0,85 · ${plain(c, "mAh")} / ${plain(avg, "mA")}", plain(h, "h"))),
            notes = listOf("Počíta sa s 85 % kapacity: samovybíjanie, teplota a vnútorný odpor ju znižujú."))
    }

    /** Wheelerov vzorec pre jednovrstvovú vzduchovú cievku; rozmery v mm, výsledok v H. */
    fun airCoil(d: Double, l: Double, n: Double) = d * d * n * n / (457.2 * d + 1016 * l) * 1e-6

    val airCoil = Calculator(
        "vzduchova-cievka", "Vzduchová cievka", "Indukčnosť jednovrstvovej valcovej cievky alebo počet závitov pre požadovanú indukčnosť.",
        "L [µH] = D² · N² / (457,2 · D + 1016 · l)   (D, l v mm)", listOf(
            Mode("Indukčnosť", listOf(Field("D", "Priemer cievky D", "mm"), Field("l", "Dĺžka vinutia l", "mm"), Field("N", "Počet závitov N"))) { v ->
                val d = v.positive("D", "Priemer"); val l = v.positive("l", "Dĺžka"); val n = v.positive("N", "Počet závitov"); val ind = airCoil(d, l, n)
                Result(listOf(Output("Indukčnosť L", eng(ind, "H"), true)), listOf(step("L = D² · N² / (457,2 · D + 1016 · l)", "${plain(d)}² · ${plain(n)}² / (457,2 · ${plain(d)} + 1016 · ${plain(l)})", eng(ind, "H"))),
                    notes = if (l < 0.4 * d) listOf("Vzorec je presný na ±1 % pri l > 0,4 · D. Táto cievka je kratšia.") else emptyList())
            },
            Mode("Počet závitov", listOf(Field("L", "Požadovaná indukčnosť L", "H"), Field("D", "Priemer cievky D", "mm"), Field("l", "Dĺžka vinutia l", "mm"))) { v ->
                val ind = v.positive("L", "Indukčnosť"); val d = v.positive("D", "Priemer"); val l = v.positive("l", "Dĺžka")
                val n = sqrt(ind * 1e6 * (457.2 * d + 1016 * l)) / d
                Result(listOf(Output("Počet závitov N", plain(n, digits = 3), true), Output("Max. priemer drôtu", plain(l / n, "mm", 2))),
                    listOf(step("N = √(L · (457,2 · D + 1016 · l)) / D", "√(${plain(ind * 1e6)} · (457,2 · ${plain(d)} + 1016 · ${plain(l)})) / ${plain(d)}", plain(n, digits = 3))))
            },
        ), "cievka vzduchová indukčnosť závity návrh wheeler",
    )

    /** IPC-2221: plocha prierezu cesty v mil² pre prúd I a oteplenie ΔT. */
    fun traceArea(i: Double, dt: Double, external: Boolean) = (i / ((if (external) 0.048 else 0.024) * dt.pow(0.44))).pow(1 / 0.725)

    private val copper = listOf("18 µm (½ oz)" to 18.0, "35 µm (1 oz)" to 35.0, "70 µm (2 oz)" to 70.0, "105 µm (3 oz)" to 105.0)

    val pcbTrace = calc(
        "sirka-cesty-dps", "Šírka cesty na DPS", "Minimálna šírka medenej cesty podľa IPC-2221, odpor a úbytok napätia na ceste.",
        "I = k · ΔT^0,44 · A^0,725", "dps plošný spoj cesta šírka prúd ipc-2221 meď",
        listOf(Field("I", "Prúd I", "A"), Field("dT", "Dovolené oteplenie ΔT", "°C", default = "10"), Field("cu", "Hrúbka medi", options = copper.map { it.first }, default = "1"),
            Field("vr", "Vrstva", options = listOf("vonkajšia", "vnútorná")), Field("len", "Dĺžka cesty", "mm", optional = true)),
    ) { v ->
        val i = v.positive("I", "Prúd"); val dt = v.positive("dT", "Oteplenie"); val t = copper[v.choice("cu")].second
        val area = traceArea(i, dt, v.choice("vr") == 0) // mil²
        val wMm = area / (t / 25.4) * 0.0254 // šírka v mil → mm
        val out = mutableListOf(Output("Min. šírka cesty", "${plain(wMm, "mm", 3)} (${plain(wMm / 0.0254, "mil", 3)})", true), Output("Prierez medi", plain(area * 0.0254 * 0.0254, "mm²", 3)))
        v.opt("len")?.let { len ->
            val r = 1.72e-8 * (len / 1000) / (wMm / 1000 * t * 1e-6)
            out += Output("Odpor cesty (20 °C)", eng(r, "Ω")); out += Output("Úbytok napätia", eng(r * i, "V")); out += Output("Strata výkonu", eng(r * i * i, "W"))
        }
        Result(out, notes = listOf("IPC-2221 platí do 35 A a šírky 10 mm; vnútorné vrstvy chladnú horšie, preto sú širšie."))
    }

    private val media = listOf("vákuum, vzduch (svetlo, rádio)" to 299_792_458.0, "koaxiálny kábel (0,66 c)" to 0.66 * 299_792_458.0,
        "zvuk vo vzduchu (20 °C)" to 343.0, "zvuk vo vode" to 1480.0)

    val frequency = Calculator(
        "frekvencia", "Frekvencia, perióda, vlnová dĺžka", "Prevod frekvencie na periódu, uhlovú frekvenciu a vlnovú dĺžku.",
        "T = 1 / f\nω = 2π · f\nλ = v / f", listOf(
            Mode("Z frekvencie", listOf(Field("f", "Frekvencia f", "Hz"), Field("m", "Prostredie", options = media.map { it.first }))) { v ->
                val f = v.positive("f", "Frekvencia"); val lambda = media[v.choice("m")].second / f
                Result(listOf(Output("Perióda T", eng(1 / f, "s"), true), Output("Uhlová frekvencia ω", plain(TWO_PI * f, "rad/s")),
                    Output("Vlnová dĺžka λ", eng(lambda, "m"), true), Output("λ / 2", eng(lambda / 2, "m")), Output("λ / 4", eng(lambda / 4, "m"))),
                    listOf(step("T = 1 / f", "1 / ${eng(f, "Hz")}", eng(1 / f, "s"))))
            },
            Mode("Z periódy", listOf(Field("T", "Perióda T", "s"))) { v ->
                val t = v.positive("T", "Perióda")
                Result(listOf(Output("Frekvencia f", eng(1 / t, "Hz"), true), Output("Uhlová frekvencia ω", plain(TWO_PI / t, "rad/s"))),
                    listOf(step("f = 1 / T", "1 / ${eng(t, "s")}", eng(1 / t, "Hz"))))
            },
        ), "frekvencia perióda vlnová dĺžka omega lambda anténa",
    )

    private fun adcFields(last: Field) = listOf(Field("n", "Rozlíšenie", "bit", default = "10"), Field("lo", "Dolné referenčné napätie", "V", default = "0"),
        Field("hi", "Horné referenčné napätie", "V", default = "5"), last)

    private fun adcLsb(v: Values): Pair<Int, Double> {
        val n = v.positive("n", "Rozlíšenie"); val lo = v.num("lo"); val hi = v.num("hi")
        if (n != floor(n) || n > 32) throw CalcException("Rozlíšenie musí byť celé číslo do 32 bitov.")
        if (hi <= lo) throw CalcException("Horná referencia musí byť vyššia ako dolná.")
        return n.toInt() to (hi - lo) / 2.0.pow(n)
    }

    val adc = Calculator(
        "adc", "A/D prevodník", "Kvantizačný krok, digitálna hodnota z napätia a napätie z digitálnej hodnoty.",
        "LSB = (U_ref+ − U_ref−) / 2ⁿ\nD = (U − U_ref−) / LSB", listOf(
            Mode("Napätie → kód", adcFields(Field("U", "Vstupné napätie U", "V"))) { v ->
                val (n, lsb) = adcLsb(v); val max = 2.0.pow(n) - 1
                val d = floor((v.num("U") - v.num("lo")) / lsb).coerceIn(0.0, max)
                Result(listOf(Output("Digitálna hodnota D", plain(d, digits = 12), true), Output("Krok LSB", eng(lsb, "V")),
                    Output("Počet úrovní", plain(2.0.pow(n), digits = 12)), Output("Binárne", d.toLong().toString(2).padStart(n, '0'))),
                    listOf(step("D = (U − U_ref−) / LSB", "(${eng(v.num("U"), "V")} − ${eng(v.num("lo"), "V")}) / ${eng(lsb, "V")}", plain(d, digits = 12))))
            },
            Mode("Kód → napätie", adcFields(Field("D", "Digitálna hodnota D"))) { v ->
                val (n, lsb) = adcLsb(v); val d = v.num("D")
                if (d < 0 || d > 2.0.pow(n) - 1 || d != floor(d)) throw CalcException("Kód musí byť celé číslo od 0 do ${plain(2.0.pow(n) - 1, digits = 12)}.")
                val u = v.num("lo") + d * lsb
                Result(listOf(Output("Napätie U", eng(u, "V"), true), Output("Krok LSB", eng(lsb, "V"))),
                    listOf(step("U = U_ref− + D · LSB", "${eng(v.num("lo"), "V")} + ${plain(d, digits = 12)} · ${eng(lsb, "V")}", eng(u, "V"))))
            },
        ), "adc a/d prevodník rozlíšenie bit lsb kvantovanie arduino",
    )

    val decibels = Calculator(
        "decibely", "Decibely", "Zosilnenie a útlm v dB z pomeru napätí alebo výkonov, prevod dBm na watty.",
        "napätie: 20 · log(U₂ / U₁)\nvýkon: 10 · log(P₂ / P₁)", listOf(
            Mode("Pomer napätí", listOf(Field("U1", "Vstupné napätie U₁", "V"), Field("U2", "Výstupné napätie U₂", "V"))) { v ->
                val r = v.positive("U2") / v.positive("U1"); val db = 20 * log10(r)
                Result(listOf(Output("Zosilnenie", plain(db, "dB"), true), Output("Pomer U₂ / U₁", plain(r))), listOf(step("20 · log(U₂ / U₁)", "20 · log(${plain(r)})", plain(db, "dB"))))
            },
            Mode("Pomer výkonov", listOf(Field("P1", "Vstupný výkon P₁", "W"), Field("P2", "Výstupný výkon P₂", "W"))) { v ->
                val r = v.positive("P2") / v.positive("P1"); val db = 10 * log10(r)
                Result(listOf(Output("Zosilnenie", plain(db, "dB"), true), Output("Pomer P₂ / P₁", plain(r))), listOf(step("10 · log(P₂ / P₁)", "10 · log(${plain(r)})", plain(db, "dB"))))
            },
            Mode("dB → pomer", listOf(Field("dB", "Hodnota", "dB"))) { v ->
                val db = v.num("dB")
                Result(listOf(Output("Pomer napätí", plain(10.0.pow(db / 20)), true), Output("Pomer výkonov", plain(10.0.pow(db / 10)), true)))
            },
            Mode("dBm ↔ W", listOf(Field("P", "Výkon P", "W"))) { v ->
                val p = v.positive("P", "Výkon"); val dbm = 10 * log10(p / 1e-3)
                Result(listOf(Output("Úroveň", plain(dbm, "dBm"), true), Output("Úroveň v dBW", plain(dbm - 30, "dBW"))), listOf(step("10 · log(P / 1 mW)", "10 · log(${eng(p, "W")} / 1 mW)", plain(dbm, "dBm"))))
            },
        ), "decibel db dbm útlm zosilnenie logaritmus",
    )

    private const val CVD_A = 3.9083e-3
    private const val CVD_B = -5.775e-7
    private const val CVD_C = -4.183e-12

    /** Callendar–Van Dusen (IEC 60751). */
    fun rtd(t: Double, r0: Double) = r0 * (1 + CVD_A * t + CVD_B * t * t + if (t < 0) CVD_C * (t - 100) * t * t * t else 0.0)

    fun rtdTemp(r: Double, r0: Double): Double {
        var t = (-CVD_A + sqrt(CVD_A * CVD_A - 4 * CVD_B * (1 - r / r0))) / (2 * CVD_B)
        if (t < 0) repeat(20) { t -= (rtd(t, r0) - r) / (rtd(t + 0.001, r0) - rtd(t, r0)) * 0.001 } // pod 0 °C Newtonova metóda
        return t
    }

    private val rtdTypes = listOf("Pt100" to 100.0, "Pt500" to 500.0, "Pt1000" to 1000.0)

    val pt100 = Calculator(
        "pt100", "Odporový teplomer Pt100", "Odpor platinového snímača pri teplote a teplota z nameraného odporu (IEC 60751).",
        "R = R₀ · (1 + A · t + B · t²)", listOf(
            Mode("Teplota → odpor", listOf(Field("typ", "Snímač", options = rtdTypes.map { it.first }), Field("t", "Teplota t", "°C"))) { v ->
                val t = v.num("t"); if (t < -200 || t > 850) throw CalcException("Rozsah snímača je −200 až 850 °C.")
                val r = rtd(t, rtdTypes[v.choice("typ")].second)
                Result(listOf(Output("Odpor R", plain(r, "Ω", 6), true)), notes = listOf("A = 3,9083·10⁻³, B = −5,775·10⁻⁷; pod 0 °C aj člen C."))
            },
            Mode("Odpor → teplota", listOf(Field("typ", "Snímač", options = rtdTypes.map { it.first }), Field("R", "Nameraný odpor R", "Ω"))) { v ->
                val r0 = rtdTypes[v.choice("typ")].second; val r = v.positive("R", "Odpor")
                if (r < rtd(-200.0, r0) || r > rtd(850.0, r0)) throw CalcException("Odpor je mimo rozsahu −200 až 850 °C.")
                Result(listOf(Output("Teplota t", plain(rtdTemp(r, r0), "°C"), true)), notes = listOf("Pri dvojvodičovom zapojení pripočítaj odpor prívodov k chybe merania."))
            },
        ), "pt100 pt1000 snímač teploty odporový teplomer rtd",
    )

    val currentLoop = Calculator(
        "prudova-slucka", "Prúdová slučka 4–20 mA", "Prevod prúdu snímača na fyzikálnu hodnotu a naopak.",
        "x = x_min + (I − 4 mA) / 16 mA · (x_max − x_min)", listOf(
            Mode("Prúd → hodnota", listOf(Field("lo", "Hodnota pri 4 mA", default = "0"), Field("hi", "Hodnota pri 20 mA", default = "100"), Field("I", "Prúd I", "mA"))) { v ->
                val i = v.num("I"); val lo = v.num("lo"); val hi = v.num("hi"); val x = lo + (i - 4) / 16 * (hi - lo)
                Result(listOf(Output("Hodnota", plain(x), true), Output("Percentá rozsahu", Num.percent((i - 4) / 16 * 100))),
                    listOf(step("x = x_min + (I − 4) / 16 · (x_max − x_min)", "${plain(lo)} + (${plain(i)} − 4) / 16 · (${plain(hi)} − ${plain(lo)})", plain(x))),
                    notes = if (i < 3.8 || i > 20.5) listOf("Prúd mimo 3,8 až 20,5 mA znamená poruchu snímača alebo prerušenú slučku (NAMUR NE 43).") else emptyList())
            },
            Mode("Hodnota → prúd", listOf(Field("lo", "Hodnota pri 4 mA", default = "0"), Field("hi", "Hodnota pri 20 mA", default = "100"), Field("x", "Hodnota"))) { v ->
                val lo = v.num("lo"); val hi = v.num("hi"); if (hi == lo) throw CalcException("Rozsah nemôže byť nulový.")
                val i = 4 + (v.num("x") - lo) / (hi - lo) * 16
                Result(listOf(Output("Prúd I", plain(i, "mA"), true)), listOf(step("I = 4 + (x − x_min) / (x_max − x_min) · 16", "4 + (${plain(v.num("x"))} − ${plain(lo)}) / (${plain(hi)} − ${plain(lo)}) · 16", plain(i, "mA"))))
            },
        ), "4-20 ma prúdová slučka snímač prevodník rozsah",
    )

    /** (priebeh, U_ef / U_m, U_stred / U_m) */
    private val waves = listOf(Triple("sínus", 1 / sqrt(2.0), 2 / PI), Triple("obdĺžnik (symetrický)", 1.0, 1.0), Triple("trojuholník", 1 / sqrt(3.0), 0.5))
    private val given = listOf("amplitúda U_m", "efektívna hodnota U_ef", "stredná hodnota (usmernená)", "špička–špička U_šš")

    val rms = calc(
        "efektivna-hodnota", "Efektívna a stredná hodnota", "Amplitúda, efektívna, stredná a špičková hodnota sínusu, obdĺžnika a trojuholníka.",
        "sínus: U_ef = U_m / √2 ≈ 0,707 · U_m\nU_stred = 2 · U_m / π ≈ 0,637 · U_m", "efektívna hodnota rms amplitúda stredná špička striedavý sínus",
        listOf(Field("w", "Priebeh", options = waves.map { it.first }), Field("g", "Zadaná veličina", options = given), Field("U", "Hodnota", "V")),
    ) { v ->
        val (_, ef, avg) = waves[v.choice("w")]; val u = v.positive("U", "Hodnota")
        val um = when (v.choice("g")) { 0 -> u; 1 -> u / ef; 2 -> u / avg; else -> u / 2 }
        Result(listOf(Output("Amplitúda U_m", eng(um, "V"), true), Output("Efektívna hodnota U_ef", eng(um * ef, "V"), true),
            Output("Stredná hodnota", eng(um * avg, "V")), Output("Špička–špička", eng(2 * um, "V")), Output("Činiteľ výkyvu U_m / U_ef", plain(1 / ef))),
            notes = listOf("Sieť 230 V je efektívna hodnota, amplitúda je 325 V."))
    }

    val electronics = listOf(reactance, filters, rcCharge, led, opAmp, lm317, ne555, heatsink, battery, airCoil, pcbTrace)
    val conversions = listOf(frequency, adc, decibels, pt100, currentLoop, rms)
}
