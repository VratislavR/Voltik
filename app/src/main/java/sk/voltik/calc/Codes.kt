package sk.voltik.calc

import sk.voltik.core.ESeries
import sk.voltik.core.Num
import java.math.BigDecimal
import java.math.MathContext
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.pow

/** Kódy a dekódery (Tabuľky 1–4, 16). */
object Codes {
    val colors = listOf("čierna", "hnedá", "červená", "oranžová", "žltá", "zelená", "modrá", "fialová", "sivá", "biela")
    private val multipliers = colors.mapIndexed { i, c -> c to i } + listOf("zlatá" to -1, "strieborná" to -2)
    private val tolerances = listOf("hnedá" to "±1 %", "červená" to "±2 %", "zelená" to "±0,5 %", "modrá" to "±0,25 %", "fialová" to "±0,1 %",
        "sivá" to "±0,05 %", "zlatá" to "±5 %", "strieborná" to "±10 %", "bez pásu" to "±20 %")
    private val tcr = listOf("hnedá" to "100 ppm/K", "červená" to "50 ppm/K", "oranžová" to "15 ppm/K", "žltá" to "25 ppm/K", "modrá" to "10 ppm/K", "fialová" to "5 ppm/K")

    /** Farby pásov (ARGB) na kreslenie rezistora a výber farieb. „bez pásu“ je priehľadná. */
    val colorArgb = mapOf(
        "čierna" to 0xFF000000, "hnedá" to 0xFF7B3F00, "červená" to 0xFFD32F2F, "oranžová" to 0xFFF57C00, "žltá" to 0xFFFDD835,
        "zelená" to 0xFF388E3C, "modrá" to 0xFF1976D2, "fialová" to 0xFF7B1FA2, "sivá" to 0xFF9E9E9E, "biela" to 0xFFFFFFFF,
        "zlatá" to 0xFFC9A227, "strieborná" to 0xFFC0C0C0, "bez pásu" to 0x00000000,
    )
    private fun swatches(names: List<String>, captions: List<String>) = names.zip(captions) { n, c -> colorArgb.getValue(n) to c }
    private val multiplierCaptions = listOf("×1", "×10", "×100", "×1k", "×10k", "×100k", "×1M", "×10M", "×100M", "×1G", "×0,1", "×0,01")

    private fun bandMode(label: String, digits: Int, withTcr: Boolean, unit: String, scale: Double, tolDefault: String) = Mode(
        label,
        (1..digits).map { Field("d$it", "$it. pás (číslica)", options = colors, default = if (it == 1) "1" else "0", swatches = swatches(colors, colors.indices.map { it.toString() })) } +
            Field("m", "Násobiteľ", options = multipliers.map { it.first }, default = "2", swatches = swatches(multipliers.map { it.first }, multiplierCaptions)) +
            Field("t", "Tolerancia", options = tolerances.map { it.first }, default = tolDefault, swatches = swatches(tolerances.map { it.first }, tolerances.map { it.second.removePrefix("±") })) +
            (if (withTcr) listOf(Field("k", "Teplotný koeficient", options = tcr.map { it.first }, swatches = swatches(tcr.map { it.first }, tcr.map { it.second.removeSuffix("/K") }))) else emptyList()),
    ) { v ->
        val digitsValue = (1..digits).fold(0) { acc, i -> acc * 10 + v.choice("d$i") }
        val exp = multipliers[v.choice("m")].second
        val value = digitsValue * 10.0.pow(exp) * scale
        val out = mutableListOf(Output("Hodnota", eng(value, unit), true), Output("Tolerancia", tolerances[v.choice("t")].second))
        if (withTcr) out += Output("Teplotný koeficient", tcr[v.choice("k")].second)
        Result(out, listOf("$digitsValue · 10^$exp = ${eng(value, unit)}"))
    }

    private val valueToColors = Mode("Hodnota → farby", listOf(Field("R", "Odpor", "Ω"), Field("b", "Počet pásov", options = listOf("4 pásy", "5 pásov")))) { v ->
        val r = v.positive("R", "Odpor"); val sig = if (v.choice("b") == 0) 2 else 3
        val rounded = BigDecimal(r).round(MathContext(sig)).toDouble()
        val exp = floor(log10(rounded)).toInt() - (sig - 1)
        if (exp !in -2..9) throw CalcException("Hodnota sa nedá zapísať farebným kódom.")
        val digits = Math.round(rounded / 10.0.pow(exp)).toString().padStart(sig, '0')
        val bands = digits.map { colors[it.digitToInt()] } + multipliers.first { it.second == exp }.first
        Result(listOf(Output("Farby", bands.joinToString(" – "), true), Output("Hodnota", eng(rounded, "Ω"))),
            notes = buildList {
                add("Za násobiteľom nasleduje pás tolerancie, napr. zlatá ±5 % alebo hnedá ±1 %.")
                if (rounded != r) add("Hodnota je zaokrúhlená na $sig platné číslice.")
            })
    }

    val resistorColors = Calculator(
        "farebny-kod", "Farebný kód rezistora", "3 až 6 pásov, aj opačný smer: hodnota → farby.", "hodnota = číslice · násobiteľ", listOf(
            bandMode("4 pásy", 2, false, "Ω", 1.0, "6"), bandMode("5 pásov", 3, false, "Ω", 1.0, "0"), bandMode("6 pásov", 3, true, "Ω", 1.0, "0"), valueToColors,
        ), "farebný kód rezistor pásy farby",
    )

    private val eiaLetters = mapOf('Z' to -3, 'Y' to -2, 'R' to -2, 'X' to -1, 'S' to -1, 'A' to 0, 'B' to 1, 'H' to 1, 'C' to 2, 'D' to 3, 'E' to 4, 'F' to 5)

    /** SMD kód rezistora: 3 alebo 4 číslice, R ako desatinná čiarka, EIA-96 (napr. 01C). */
    fun smdResistor(code: String): Double? {
        val c = code.trim().uppercase()
        return when {
            c.matches(Regex("0+")) -> 0.0
            c.matches(Regex("\\d*R\\d*")) && c.length > 1 -> c.replace('R', '.').let { if (it.startsWith(".")) "0$it" else it }.toDoubleOrNull()
            c.matches(Regex("\\d{3,4}")) -> c.dropLast(1).toDouble() * 10.0.pow(c.last().digitToInt())
            c.matches(Regex("\\d{2}[A-Z]")) -> {
                val idx = c.take(2).toInt()
                val exp = eiaLetters[c.last()] ?: return null
                if (idx !in 1..96) null else ESeries.values("E96")[idx - 1] * 100 * 10.0.pow(exp)
            }
            else -> null
        }
    }

    val smd = calc(
        "smd", "SMD kód rezistora", "3 a 4 číslice, R ako desatinná čiarka a kód EIA-96.", "103 = 10 · 10³ Ω · 4R7 = 4,7 Ω · 01C = 10 kΩ",
        "smd kód rezistor eia-96",
        listOf(Field("c", "Kód na rezistore", text = true, hint = "napr. 472, 1002, 4R7, 01C")),
    ) { v ->
        val code = v.text("c")
        val r = smdResistor(code) ?: throw CalcException("Kód „$code“ nepoznám. Skús 3 až 4 číslice, R alebo EIA-96 (napr. 01C).")
        val c = code.trim().uppercase()
        val tol = when { c.matches(Regex("\\d{4}")) || c.matches(Regex("\\d{2}[A-Z]")) -> "zvyčajne ±1 %"; else -> "zvyčajne ±5 %" }
        Result(listOf(Output("Odpor", if (r == 0.0) "0 Ω (prepojka)" else eng(r, "Ω"), true), Output("Tolerancia", tol)),
            notes = listOf("Niektorí výrobcovia značia ±1 % aj trojmiestnym kódom s podčiarknutím."))
    }

    private val capTolerances = mapOf('B' to "±0,1 pF", 'C' to "±0,25 pF", 'D' to "±0,5 pF", 'F' to "±1 %", 'G' to "±2 %", 'J' to "±5 %",
        'K' to "±10 %", 'M' to "±20 %", 'Z' to "+80 / −20 %")

    /** Kód kondenzátora → kapacita vo faradoch a tolerancia. */
    fun capacitor(code: String): Pair<Double, String?>? {
        var c = code.trim().replace(" ", "")
        var tol: String? = null
        if (c.length > 1 && c.last().uppercaseChar() in capTolerances && c[c.length - 2].isDigit()) {
            tol = capTolerances[c.last().uppercaseChar()]; c = c.dropLast(1)
        }
        val value = when {
            c.matches(Regex("\\d{3}")) -> c.take(2).toDouble() * 10.0.pow(c.last().digitToInt()) * 1e-12
            c.matches(Regex("\\d{1,2}")) -> c.toDouble() * 1e-12
            c.matches(Regex("\\d+[Rr]\\d+")) -> c.replace(Regex("[Rr]"), ".").toDouble() * 1e-12
            c.matches(Regex("\\d*[pnuµμ]\\d*")) -> Num.parse(if (c.first().isDigit()) c else "0$c")
            c.matches(Regex("[.,]\\d+|\\d+[.,]\\d+")) -> c.replace(',', '.').let { if (it.startsWith(".")) "0$it" else it }.toDouble() * 1e-6
            else -> null
        } ?: return null
        return value to tol
    }

    val capacitorCodes = calc(
        "kody-kondenzatorov", "Kódy kondenzátorov", "Číselný kód, písmeno tolerancie, zápis 4n7 a desatinné µF.", "104 = 10 · 10⁴ pF = 100 nF",
        "kondenzátor kód 104 tolerancia keramický fóliový",
        listOf(Field("c", "Kód na kondenzátore", text = true, hint = "napr. 104K, 47, 4n7, 2R2, 0,1")),
    ) { v ->
        val (value, tol) = capacitor(v.text("c")) ?: throw CalcException("Kód nepoznám. Skús napr. 104, 104K, 4n7 alebo 0,1.")
        Result(listOfNotNull(Output("Kapacita", eng(value, "F"), true), Output("V pikofaradoch", plain(value * 1e12, "pF", 6)), tol?.let { Output("Tolerancia", it) }),
            notes = listOf("Samotné desatinné číslo (napr. 0,1) býva v µF. Dvojmiestne číslo je priamo v pF."))
    }

    val inductorCodes = Calculator(
        "kody-cievok", "Kódy cievok", "Farebný kód (v µH) a SMD kód cievok.", "4R7 = 4,7 µH · 101 = 100 µH", listOf(
            bandMode("Farebný kód", 2, false, "H", 1e-6, "6"),
            Mode("SMD kód", listOf(Field("c", "Kód na cievke", text = true, hint = "napr. 4R7, 101, R10"))) { v ->
                val c = v.text("c").trim().uppercase()
                val uh = when {
                    c.matches(Regex("\\d*R\\d+")) -> c.replace('R', '.').let { if (it.startsWith(".")) "0$it" else it }.toDouble()
                    c.matches(Regex("\\d{3}")) -> c.take(2).toDouble() * 10.0.pow(c.last().digitToInt())
                    else -> throw CalcException("Kód nepoznám. Skús napr. 4R7, 101 alebo R10.")
                }
                Result(listOf(Output("Indukčnosť", eng(uh * 1e-6, "H"), true)), listOf("Základná jednotka kódu je µH."))
            },
        ), "cievka tlmivka kód farby smd",
    )

    val ipFirst = listOf("X – neskúšané", "0 – bez ochrany", "1 – predmety nad 50 mm (chrbát ruky)", "2 – predmety nad 12,5 mm (prst)",
        "3 – predmety nad 2,5 mm (nástroj)", "4 – predmety nad 1 mm (drôt)", "5 – chránené pred prachom", "6 – prachotesné")
    val ipSecond = listOf("X – neskúšané", "0 – bez ochrany", "1 – zvislo kvapkajúca voda", "2 – kvapky pri náklone do 15°", "3 – striekajúca voda do 60° (dážď)",
        "4 – striekajúca voda zo všetkých strán", "5 – vodný prúd", "6 – silný vodný prúd", "7 – dočasné ponorenie (1 m, 30 min)",
        "8 – trvalé ponorenie (podľa výrobcu)", "9 – vysokotlakový prúd horúcej vody")

    val ip = calc(
        "ip", "Krytie IP", "Význam číslic IP kódu podľa STN EN 60529.", "IP + ochrana pred dotykom a cudzími telesami + ochrana pred vodou",
        "ip krytie stupeň ochrany voda prach",
        listOf(Field("a", "1. číslica (dotyk, prach)", options = ipFirst, default = "5"), Field("b", "2. číslica (voda)", options = ipSecond, default = "5")),
    ) { v ->
        val a = ipFirst[v.choice("a")]; val b = ipSecond[v.choice("b")]
        Result(listOf(Output("Kód", "IP${a.first()}${b.first()}", true), Output("Dotyk a cudzie telesá", a.substringAfter("– ")), Output("Voda", b.substringAfter("– "))),
            notes = listOf("Kúpeľňa: zóna 0 aspoň IPX7, zóny 1 a 2 aspoň IPX4 (pri čistení prúdom vody IPX5)."))
    }

    val all = listOf(resistorColors, smd, capacitorCodes, inductorCodes, ip)
}
