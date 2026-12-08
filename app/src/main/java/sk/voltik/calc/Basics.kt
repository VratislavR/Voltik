package sk.voltik.calc

import sk.voltik.core.ESeries
import sk.voltik.core.Num
import kotlin.math.abs
import kotlin.math.sqrt

/** Kalkulačky 1.1 Základy obvodov (docs/ROZSAH-APLIKACIE.md). */
object Basics {

    private fun nearestE(r: Double, series: String = "E24"): List<Output> {
        val e = ESeries.nearest(r, series)
        return listOf(Output("Najbližšia hodnota $series", "${eng(e, "Ω")} (chyba ${Num.percent((e - r) / r * 100)})"))
    }

    private fun requirePositive(vararg values: Double?) {
        if (values.any { it != null && it <= 0 }) throw CalcException("Hodnoty musia byť väčšie ako 0.")
    }

    val ohm = calc(
        "ohm", "Ohmov zákon a výkon", "Zadaj ľubovoľné dve hodnoty, ostatné sa dopočítajú.",
        "U = R · I\nP = U · I", "napätie prúd odpor výkon koleso",
        listOf(
            Field("U", "Napätie U", "V", optional = true), Field("I", "Prúd I", "A", optional = true),
            Field("R", "Odpor R", "Ω", optional = true), Field("P", "Výkon P", "W", optional = true),
        ),
        Schematics.ohm,
    ) { v ->
        val (u0, i0, r0, p0) = listOf(v.opt("U"), v.opt("I"), v.opt("R"), v.opt("P"))
        if (listOfNotNull(u0, i0, r0, p0).size != 2) throw CalcException("Zadaj presne dve hodnoty, ostatné nechaj prázdne.")
        requirePositive(u0, i0, r0, p0)
        val s = mutableListOf<String>()
        val u: Double; val i: Double; val r: Double; val p: Double
        when {
            u0 != null && i0 != null -> { u = u0; i = i0; r = u / i; p = u * i
                s += step("R = U / I", "${eng(u, "V")} / ${eng(i, "A")}", eng(r, "Ω")); s += step("P = U · I", "${eng(u, "V")} · ${eng(i, "A")}", eng(p, "W")) }
            u0 != null && r0 != null -> { u = u0; r = r0; i = u / r; p = u * u / r
                s += step("I = U / R", "${eng(u, "V")} / ${eng(r, "Ω")}", eng(i, "A")); s += step("P = U² / R", "(${eng(u, "V")})² / ${eng(r, "Ω")}", eng(p, "W")) }
            i0 != null && r0 != null -> { i = i0; r = r0; u = r * i; p = i * i * r
                s += step("U = R · I", "${eng(r, "Ω")} · ${eng(i, "A")}", eng(u, "V")); s += step("P = I² · R", "(${eng(i, "A")})² · ${eng(r, "Ω")}", eng(p, "W")) }
            p0 != null && u0 != null -> { p = p0; u = u0; i = p / u; r = u * u / p
                s += step("I = P / U", "${eng(p, "W")} / ${eng(u, "V")}", eng(i, "A")); s += step("R = U² / P", "(${eng(u, "V")})² / ${eng(p, "W")}", eng(r, "Ω")) }
            p0 != null && i0 != null -> { p = p0; i = i0; u = p / i; r = p / (i * i)
                s += step("U = P / I", "${eng(p, "W")} / ${eng(i, "A")}", eng(u, "V")); s += step("R = P / I²", "${eng(p, "W")} / (${eng(i, "A")})²", eng(r, "Ω")) }
            else -> { p = p0!!; r = r0!!; u = sqrt(p * r); i = sqrt(p / r)
                s += step("U = √(P · R)", "√(${eng(p, "W")} · ${eng(r, "Ω")})", eng(u, "V")); s += step("I = √(P / R)", "√(${eng(p, "W")} / ${eng(r, "Ω")})", eng(i, "A")) }
        }
        Result(
            listOf(Output("Napätie U", eng(u, "V"), u0 == null, "U"), Output("Prúd I", eng(i, "A"), i0 == null, "I"),
                Output("Odpor R", eng(r, "Ω"), r0 == null, "R"), Output("Výkon P", eng(p, "W"), p0 == null, "P")) + nearestE(r),
            s,
        )
    }

    val energy = Calculator(
        "energia", "Práca, energia, účinnosť", "Energia spotrebovaná za čas a účinnosť zariadenia.",
        "W = P · t\nη = P₂ / P₁", listOf(
            Mode("Energia", listOf(Field("P", "Výkon P", "W"), Field("t", "Čas t", "h"))) { v ->
                val p = v.positive("P", "Výkon"); val t = v.positive("t", "Čas")
                val kwh = p * t / 1000
                Result(
                    listOf(Output("Energia", plain(kwh, "kWh"), true), Output("Energia v jouloch", eng(p * t * 3600, "J"))),
                    listOf(step("W = P · t", "${eng(p, "W")} · ${plain(t, "h")}", plain(kwh, "kWh")), "1 kWh = 3,6 MJ"),
                )
            },
            Mode("Účinnosť", listOf(Field("P1", "Príkon P₁", "W"), Field("P2", "Výkon P₂", "W"))) { v ->
                val p1 = v.positive("P1", "Príkon"); val p2 = v.positive("P2", "Výkon")
                if (p2 > p1) throw CalcException("Výkon nemôže byť väčší ako príkon.")
                Result(
                    listOf(Output("Účinnosť η", Num.percent(p2 / p1 * 100), true), Output("Straty ΔP", eng(p1 - p2, "W"))),
                    listOf(step("η = P₂ / P₁", "${eng(p2, "W")} / ${eng(p1, "W")}", Num.percent(p2 / p1 * 100)),
                        step("ΔP = P₁ − P₂", "${eng(p1, "W")} − ${eng(p2, "W")}", eng(p1 - p2, "W"))),
                )
            },
        ), "práca energia kwh účinnosť straty",
    )

    /** Sériové/paralelné spájanie: pri R a L sa sériovo sčítava, pri C paralelne. */
    private fun combo(id: String, title: String, sym: String, unit: String, symbol: Symbol, sumInSeries: Boolean, keywords: String): Calculator {
        val fields = (1..4).map { Field("x$it", "$sym$it", unit, optional = it > 2) }
        fun mode(series: Boolean) = Mode(if (series) "Sériovo" else "Paralelne", fields,
            if (series) Schematics.series(symbol, sym) else Schematics.parallel(symbol, sym)) { v ->
            val xs = (1..4).mapNotNull { v.opt("x$it") }
            requirePositive(*xs.toTypedArray())
            val sum = series == sumInSeries
            val total = if (sum) xs.sum() else 1 / xs.sumOf { 1 / it }
            val f = if (sum) "$sym = " + xs.indices.joinToString(" + ") { "$sym${it + 1}" }
            else "1/$sym = " + xs.indices.joinToString(" + ") { "1/$sym${it + 1}" }
            val subst = if (sum) xs.joinToString(" + ") { eng(it, unit) } else xs.joinToString(" + ") { "1/${eng(it, unit)}" }
            Result(listOf(Output("Výsledná hodnota $sym", eng(total, unit), true, "total")), listOf(step(f, subst, "$sym = ${eng(total, unit)}")))
        }
        return Calculator(id, title, "Zadaj 2 až 4 hodnoty.", if (sumInSeries) "sériovo: súčet · paralelne: súčet prevrátených hodnôt"
        else "paralelne: súčet · sériovo: súčet prevrátených hodnôt", listOf(mode(true), mode(false)), keywords)
    }

    private val designFromE = Mode(
        "Návrh z radu E",
        listOf(Field("T", "Požadovaný odpor", "Ω"), Field("s", "Rad", options = ESeries.names, default = "2")),
    ) { v ->
        val t = v.positive("T", "Odpor"); val series = ESeries.names[v.choice("s")]
        val all = ESeries.range(series, -1, 7).filter { it >= t / 1000 && it <= t * 1000 }
        val single = ESeries.nearest(t, series)
        val ser = all.filter { it < t }.map { a -> a to ESeries.nearest(t - a, series) }.minByOrNull { abs(it.first + it.second - t) }
        val par = all.filter { it > t }.mapNotNull { a -> (1 / (1 / t - 1 / a)).let { if (it > 0) a to ESeries.nearest(it, series) else null } }
            .minByOrNull { abs(1 / (1 / it.first + 1 / it.second) - t) }
        fun err(x: Double) = Num.percent((x - t) / t * 100)
        val out = mutableListOf(Output("Jeden rezistor", "${eng(single, "Ω")} (chyba ${err(single)})", true))
        ser?.let { (a, b) -> out += Output("Dva sériovo", "${eng(a, "Ω")} + ${eng(b, "Ω")} = ${eng(a + b, "Ω")} (chyba ${err(a + b)})") }
        par?.let { (a, b) -> val x = 1 / (1 / a + 1 / b); out += Output("Dva paralelne", "${eng(a, "Ω")} ∥ ${eng(b, "Ω")} = ${eng(x, "Ω")} (chyba ${err(x)})") }
        Result(out, notes = listOf("Chyba je odchýlka od požadovanej hodnoty, bez tolerancie rezistorov."))
    }

    val resistors = combo("rezistory", "Rezistory sériovo a paralelne", "R", "Ω", Symbol.RESISTOR, true, "rezistor sériovo paralelne kombinácia rad e návrh")
        .let { Calculator(it.id, it.title, it.description, it.formula, it.modes + designFromE, it.keywords) }
    val capacitors = combo("kondenzatory", "Kondenzátory sériovo a paralelne", "C", "F", Symbol.CAPACITOR, false, "kondenzátor kapacita sériovo paralelne")
    val inductors = combo("cievky", "Cievky sériovo a paralelne", "L", "H", Symbol.INDUCTOR, true, "cievka indukčnosť sériovo paralelne")

    val divider = Calculator(
        "delic", "Delič napätia", "Nezaťažený aj zaťažený delič; návrh R2 z radu E24.", "U₂ = U · R2 / (R1 + R2)", listOf(
            Mode("Výstupné napätie", listOf(Field("U", "Vstupné napätie U", "V"), Field("R1", "R1", "Ω"), Field("R2", "R2", "Ω"),
                Field("RL", "Záťaž RL", "Ω", optional = true, hint = "Nechaj prázdne pre nezaťažený delič")), Schematics.divider(true)) { v ->
                val u = v.positive("U", "Napätie"); val r1 = v.positive("R1"); val r2 = v.positive("R2"); val rl = v.opt("RL")
                requirePositive(rl)
                val s = mutableListOf<String>()
                val r2e = if (rl != null) (r2 * rl / (r2 + rl)).also { s += step("R2∥RL = R2 · RL / (R2 + RL)", "${eng(r2, "Ω")} · ${eng(rl, "Ω")} / (${eng(r2, "Ω")} + ${eng(rl, "Ω")})", eng(it, "Ω")) } else r2
                val u2 = u * r2e / (r1 + r2e); val i = u / (r1 + r2e)
                s += step("U₂ = U · R2 / (R1 + R2)", "${eng(u, "V")} · ${eng(r2e, "Ω")} / (${eng(r1, "Ω")} + ${eng(r2e, "Ω")})", eng(u2, "V"))
                s += step("I = U / (R1 + R2)", "${eng(u, "V")} / ${eng(r1 + r2e, "Ω")}", eng(i, "A"))
                Result(listOf(Output("Výstupné napätie U₂", eng(u2, "V"), true, "U2"), Output("Prúd deličom I", eng(i, "A")),
                    Output("Výkon na R1", eng(i * i * r1, "W")), Output("Výkon na R2", eng((u2 * u2) / r2, "W"))), s)
            },
            Mode("Návrh R2", listOf(Field("U", "Vstupné napätie U", "V"), Field("U2", "Požadované U₂", "V"), Field("R1", "R1", "Ω")), Schematics.divider(false)) { v ->
                val u = v.positive("U", "Napätie"); val u2 = v.positive("U2", "U₂"); val r1 = v.positive("R1")
                if (u2 >= u) throw CalcException("U₂ musí byť menšie ako U.")
                val r2 = r1 * u2 / (u - u2); val e = ESeries.nearest(r2, "E24"); val real = u * e / (r1 + e)
                Result(listOf(Output("R2 presne", eng(r2, "Ω"), true, "R2"), Output("R2 z radu E24", eng(e, "Ω")), Output("U₂ s rezistorom E24", eng(real, "V"))),
                    listOf(step("R2 = R1 · U₂ / (U − U₂)", "${eng(r1, "Ω")} · ${eng(u2, "V")} / (${eng(u, "V")} − ${eng(u2, "V")})", eng(r2, "Ω"))))
            },
        ), "delič napätia potenciometer zaťažený",
    )

    val currentDivider = calc(
        "delic-prudu", "Delič prúdu", "Rozdelenie prúdu do dvoch paralelných vetiev.", "I₁ = I · R2 / (R1 + R2)", "delič prúdu paralelne vetvy",
        listOf(Field("I", "Celkový prúd I", "A"), Field("R1", "R1", "Ω"), Field("R2", "R2", "Ω")),
        Schematics.currentDivider,
    ) { v ->
        val i = v.positive("I", "Prúd"); val r1 = v.positive("R1"); val r2 = v.positive("R2")
        val i1 = i * r2 / (r1 + r2); val i2 = i * r1 / (r1 + r2)
        Result(listOf(Output("Prúd I₁ (cez R1)", eng(i1, "A"), true, "I1"), Output("Prúd I₂ (cez R2)", eng(i2, "A"), true, "I2")),
            listOf(step("I₁ = I · R2 / (R1 + R2)", "${eng(i, "A")} · ${eng(r2, "Ω")} / ${eng(r1 + r2, "Ω")}", eng(i1, "A")),
                step("I₂ = I · R1 / (R1 + R2)", "${eng(i, "A")} · ${eng(r1, "Ω")} / ${eng(r1 + r2, "Ω")}", eng(i2, "A"))))
    }

    val ratio = calc(
        "pomer", "Pomer rezistorov", "Dvojica rezistorov z radu E s pomerom čo najbližším požadovanému.", "k = R1 / R2", "pomer rezistorov rad e",
        listOf(Field("k", "Požadovaný pomer R1 / R2"), Field("s", "Rad", options = ESeries.names, default = "2")),
    ) { v ->
        val k = v.positive("k", "Pomer"); val series = ESeries.names[v.choice("s")]
        val vals = ESeries.range(series, 0, 1)
        val best = vals.flatMap { a -> vals.map { b -> a to b } }.minBy { (a, b) -> abs(a / b / k - 1) }
        val real = best.first / best.second
        Result(listOf(Output("R1", eng(best.first, "Ω"), true), Output("R2", eng(best.second, "Ω"), true),
            Output("Skutočný pomer", "${plain(real)} (chyba ${Num.percent((real - k) / k * 100)})")),
            notes = listOf("Obe hodnoty môžeš vynásobiť rovnakou mocninou 10 (napr. ×1 k)."))
    }

    val source = calc(
        "zdroj", "Skutočný zdroj napätia", "Svorkové napätie, skratový prúd a prispôsobenie záťaže.", "U = U₀ − Rᵢ · I", "zdroj vnútorný odpor svorkové napätie skrat prispôsobenie",
        listOf(Field("U0", "Napätie naprázdno U₀", "V"), Field("Ri", "Vnútorný odpor Rᵢ", "Ω"), Field("RL", "Záťaž Rz", "Ω")),
        Schematics.source,
    ) { v ->
        val u0 = v.positive("U0", "U₀"); val ri = v.positive("Ri", "Rᵢ"); val rl = v.positive("RL", "Rz")
        val i = u0 / (ri + rl); val u = u0 - ri * i
        Result(listOf(Output("Prúd I", eng(i, "A"), true, "I"), Output("Svorkové napätie U", eng(u, "V"), true, "U"),
            Output("Výkon v záťaži", eng(i * i * rl, "W")), Output("Účinnosť", Num.percent(rl / (ri + rl) * 100)),
            Output("Skratový prúd Iₖ", eng(u0 / ri, "A")), Output("Max. výkon (Rz = Rᵢ)", eng(u0 * u0 / (4 * ri), "W"))),
            listOf(step("I = U₀ / (Rᵢ + Rz)", "${eng(u0, "V")} / (${eng(ri, "Ω")} + ${eng(rl, "Ω")})", eng(i, "A")),
                step("U = U₀ − Rᵢ · I", "${eng(u0, "V")} − ${eng(ri, "Ω")} · ${eng(i, "A")}", eng(u, "V")),
                step("Iₖ = U₀ / Rᵢ", "${eng(u0, "V")} / ${eng(ri, "Ω")}", eng(u0 / ri, "A"))))
    }

    val bridge = Calculator(
        "mostik", "Wheatstonov mostík", "Ľavá vetva R1 (hore) a R2 (dole), pravá vetva R3 (hore) a Rx/R4 (dole).", "R1 / R2 = R3 / Rx", listOf(
            Mode("Vyvážený mostík", listOf(Field("R1", "R1", "Ω"), Field("R2", "R2", "Ω"), Field("R3", "R3", "Ω")), Schematics.bridge(false)) { v ->
                val r1 = v.positive("R1"); val r2 = v.positive("R2"); val r3 = v.positive("R3"); val rx = r2 * r3 / r1
                Result(listOf(Output("Neznámy odpor Rx", eng(rx, "Ω"), true, "Rx")),
                    listOf(step("Rx = R2 · R3 / R1", "${eng(r2, "Ω")} · ${eng(r3, "Ω")} / ${eng(r1, "Ω")}", eng(rx, "Ω"))))
            },
            Mode("Napätie v diagonále", listOf(Field("U", "Napájacie napätie U", "V"), Field("R1", "R1", "Ω"), Field("R2", "R2", "Ω"),
                Field("R3", "R3", "Ω"), Field("R4", "R4", "Ω")), Schematics.bridge(true)) { v ->
                val u = v.positive("U", "Napätie"); val r1 = v.positive("R1"); val r2 = v.positive("R2"); val r3 = v.positive("R3"); val r4 = v.positive("R4")
                val ud = u * (r2 / (r1 + r2) - r4 / (r3 + r4))
                Result(listOf(Output("Napätie v diagonále U_AB", eng(ud, "V"), true, "UAB")),
                    listOf(step("U_AB = U · (R2/(R1+R2) − R4/(R3+R4))", "${eng(u, "V")} · (${plain(r2 / (r1 + r2))} − ${plain(r4 / (r3 + r4))})", eng(ud, "V"))),
                    notes = listOf("Pri U_AB = 0 je mostík vyvážený."))
            },
        ), "wheatstone mostík vyvážený meranie odporu",
    )

    val starDelta = Calculator(
        "y-delta", "Prepočet hviezda ↔ trojuholník", "Náhrada zapojenia rezistorov do trojuholníka (Δ) hviezdou (Y) a naopak.", "R1 = R12 · R31 / (R12 + R23 + R31)", listOf(
            Mode("Δ → Y", listOf(Field("a", "R12", "Ω"), Field("b", "R23", "Ω"), Field("c", "R31", "Ω"))) { v ->
                val a = v.positive("a", "R12"); val b = v.positive("b", "R23"); val c = v.positive("c", "R31"); val sum = a + b + c
                Result(listOf(Output("R1", eng(a * c / sum, "Ω"), true), Output("R2", eng(a * b / sum, "Ω"), true), Output("R3", eng(b * c / sum, "Ω"), true)),
                    listOf(step("R1 = R12 · R31 / ΣR", "${eng(a, "Ω")} · ${eng(c, "Ω")} / ${eng(sum, "Ω")}", eng(a * c / sum, "Ω")),
                        step("R2 = R12 · R23 / ΣR", "${eng(a, "Ω")} · ${eng(b, "Ω")} / ${eng(sum, "Ω")}", eng(a * b / sum, "Ω")),
                        step("R3 = R23 · R31 / ΣR", "${eng(b, "Ω")} · ${eng(c, "Ω")} / ${eng(sum, "Ω")}", eng(b * c / sum, "Ω"))))
            },
            Mode("Y → Δ", listOf(Field("a", "R1", "Ω"), Field("b", "R2", "Ω"), Field("c", "R3", "Ω"))) { v ->
                val a = v.positive("a", "R1"); val b = v.positive("b", "R2"); val c = v.positive("c", "R3"); val p = a * b + b * c + c * a
                Result(listOf(Output("R12", eng(p / c, "Ω"), true), Output("R23", eng(p / a, "Ω"), true), Output("R31", eng(p / b, "Ω"), true)),
                    listOf("Σ = R1·R2 + R2·R3 + R3·R1 = ${eng(p, "Ω²")}",
                        step("R12 = Σ / R3", "${eng(p, "Ω²")} / ${eng(c, "Ω")}", eng(p / c, "Ω")),
                        step("R23 = Σ / R1", "${eng(p, "Ω²")} / ${eng(a, "Ω")}", eng(p / a, "Ω")),
                        step("R31 = Σ / R2", "${eng(p, "Ω²")} / ${eng(b, "Ω")}", eng(p / b, "Ω"))))
            },
        ), "hviezda trojuholník y delta prepočet",
    )

    /** Rezistivita pri 20 °C v Ω·mm²/m a teplotný súčiniteľ v 1/K (hodnoty z Elektro ťaháku). */
    val materials = listOf(Triple("Meď (Cu)", 0.0178, 0.0039), Triple("Hliník (Al)", 0.0285, 0.0040), Triple("Striebro (Ag)", 0.0163, 0.0038))

    val wireResistance = calc(
        "odpor-vodica", "Odpor vodiča a vplyv teploty", "Odpor vodiča z materiálu, dĺžky, prierezu a teploty.", "R = ρ · l / S\nRϑ = R₂₀ · (1 + α · Δϑ)",
        "odpor vodiča rezistivita teplota meď hliník",
        listOf(Field("m", "Materiál", options = materials.map { it.first }), Field("l", "Dĺžka l", "m"), Field("S", "Prierez S", "mm²"),
            Field("t", "Teplota ϑ", "°C", default = "20")),
    ) { v ->
        val (name, rho, alpha) = materials[v.choice("m")]
        val l = v.positive("l", "Dĺžka"); val s = v.positive("S", "Prierez"); val t = v.num("t")
        val r20 = rho * l / s; val rt = r20 * (1 + alpha * (t - 20))
        Result(listOf(Output("Odpor pri 20 °C", eng(r20, "Ω")), Output("Odpor pri ${plain(t, "°C")}", eng(rt, "Ω"), true)),
            listOf("$name: ρ = ${plain(rho, "Ω·mm²/m")}, α = ${plain(alpha, "1/K")}",
                step("R₂₀ = ρ · l / S", "${plain(rho)} · ${plain(l, "m")} / ${plain(s, "mm²")}", eng(r20, "Ω")),
                step("Rϑ = R₂₀ · (1 + α · (ϑ − 20))", "${eng(r20, "Ω")} · (1 + ${plain(alpha)} · ${plain(t - 20)})", eng(rt, "Ω"))))
    }

    val all = listOf(ohm, energy, resistors, capacitors, inductors, divider, currentDivider, ratio, source, bridge, starDelta, wireResistance)
}
