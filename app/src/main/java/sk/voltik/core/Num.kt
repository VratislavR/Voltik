package sk.voltik.core

import java.math.BigDecimal
import java.math.MathContext
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.log10
import kotlin.math.pow
import kotlin.math.roundToInt

/** Čísla po slovensky: desatinná čiarka, predpony SI (4,7k · 4k7 · 100n · 2,2 M). */
object Num {
    private val prefixes = mapOf(
        'p' to -12, 'n' to -9, 'u' to -6, 'µ' to -6, 'μ' to -6, 'm' to -3, 'k' to 3, 'M' to 6, 'G' to 9,
    )
    private val pattern = Regex("""^([+-]?(?:\d+(?:[.,]\d*)?|[.,]\d+)(?:[eE][+-]?\d+)?)\s*([pnuµμmkMG])?(\d*)$""")

    /** Vráti číslo alebo null, ak text nie je platná hodnota. Jednotka na konci (napr. „Ω“) sa ignoruje. */
    fun parse(text: String, unit: String = ""): Double? {
        var t = text.trim().replace(" ", "").replace(" ", "")
        if (unit.isNotEmpty() && t.endsWith(unit)) t = t.dropLast(unit.length)
        val m = pattern.matchEntire(t) ?: return null
        val (num, prefix, tail) = m.destructured
        if (tail.isNotEmpty() && (prefix.isEmpty() || num.contains(',') || num.contains('.'))) return null
        // „4k7“: predpona slúži ako desatinná čiarka
        val base = (if (tail.isNotEmpty()) "$num.$tail" else num).replace(',', '.').toDoubleOrNull() ?: return null
        val exp = prefix.firstOrNull()?.let { prefixes.getValue(it) } ?: 0
        return base * 10.0.pow(exp)
    }

    private val engPrefix = mapOf(-12 to "p", -9 to "n", -6 to "µ", -3 to "m", 0 to "", 3 to "k", 6 to "M", 9 to "G")

    /** Inžiniersky zápis s predponou: 0.0047 → „4,7 m“ + jednotka. */
    fun eng(value: Double, unit: String, digits: Int = 4): String {
        if (value == 0.0 || !value.isFinite()) return plain(value, unit, digits)
        var exp = (floor(log10(abs(value)) / 3) * 3).toInt().coerceIn(-12, 9)
        var mantissa = round(value / 10.0.pow(exp), digits)
        if (abs(mantissa) >= 1000 && exp < 9) { exp += 3; mantissa = round(value / 10.0.pow(exp), digits) }
        return join(decimal(mantissa), engPrefix.getValue(exp) + unit)
    }

    /** Bez predpony (%, °C, €, kWh…), na daný počet platných číslic. */
    fun plain(value: Double, unit: String = "", digits: Int = 4): String = when {
        value.isNaN() -> join("—", unit)
        value.isInfinite() -> join(if (value > 0) "∞" else "−∞", unit)
        else -> join(decimal(round(value, digits)), unit)
    }

    private fun join(number: String, unit: String) = if (unit.isEmpty()) number else "$number $unit"

    private fun round(v: Double, digits: Int): Double =
        if (v == 0.0) 0.0 else BigDecimal(v).round(MathContext(digits)).toDouble()

    private fun decimal(v: Double): String {
        val s = BigDecimal(v.toString()).stripTrailingZeros().toPlainString()
        return s.replace('.', ',').replace("-", "−")
    }

    /** Percentá s jedným desatinným miestom. */
    fun percent(v: Double) = plain((v * 10).roundToInt() / 10.0, "%", 6)
}

/** Rady E (IEC 60063). */
object ESeries {
    private val e24 = listOf(1.0, 1.1, 1.2, 1.3, 1.5, 1.6, 1.8, 2.0, 2.2, 2.4, 2.7, 3.0, 3.3, 3.6, 3.9, 4.3, 4.7, 5.1, 5.6, 6.2, 6.8, 7.5, 8.2, 9.1)
    val names = listOf("E6", "E12", "E24", "E48", "E96", "E192")

    fun values(name: String): List<Double> = when (name) {
        "E6" -> e24.filterIndexed { i, _ -> i % 4 == 0 }
        "E12" -> e24.filterIndexed { i, _ -> i % 2 == 0 }
        "E24" -> e24
        else -> {
            val n = name.drop(1).toInt()
            // E48–E192 sa zaokrúhľujú na 3 platné číslice; jediná výnimka normy je 9,20 v E192.
            (0 until n).map { i -> if (n == 192 && i == 185) 9.20 else Math.round(10.0.pow(i.toDouble() / n) * 100) / 100.0 }
        }
    }

    /** Najbližšia hodnota z radu (relatívne, cez všetky dekády). */
    fun nearest(value: Double, name: String): Double {
        require(value > 0)
        val decade = 10.0.pow(floor(log10(value)))
        val candidates = values(name).map { it * decade } + values(name).first() * decade * 10
        return candidates.minBy { abs(log10(it / value)) }.let { BigDecimal(it).round(MathContext(3)).toDouble() }
    }

    /** Všetky hodnoty radu v rozsahu dekád 10^from … 10^to. */
    fun range(name: String, from: Int, to: Int): List<Double> =
        (from..to).flatMap { d -> values(name).map { BigDecimal(it * 10.0.pow(d)).round(MathContext(3)).toDouble() } }
}
