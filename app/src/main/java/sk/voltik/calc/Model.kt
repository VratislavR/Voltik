package sk.voltik.calc

import sk.voltik.core.Num

/** Vstupné pole kalkulačky. `options` != null → výber zo zoznamu (hodnota = index). `text` → voľný text (kódy). */
data class Field(
    val id: String,
    val label: String,
    val unit: String = "",
    val default: String = "",
    val optional: Boolean = false,
    val options: List<String>? = null,
    val text: Boolean = false,
    val hint: String = "",
    val swatches: List<Pair<Long, String>>? = null, // (ARGB farba, popis) pre každú možnosť → vizuálny výber farebného kódu
)

data class Output(val label: String, val value: String, val main: Boolean = false, val key: String? = null) // key = id dlaždice v schéme

data class Result(
    val outputs: List<Output>,
    val steps: List<String> = emptyList(),
    val notes: List<String> = emptyList(),
    val ok: Boolean? = null, // true/false = vyhovuje / nevyhovuje (kontrolné výpočty)
)

class CalcException(message: String) : Exception(message)

/** Hodnoty zadané používateľom, už prevedené na čísla v základných jednotkách. */
class Values(private val numbers: Map<String, Double?>, private val texts: Map<String, String>) {
    fun num(id: String): Double = numbers[id] ?: throw CalcException("Zadaj všetky povinné hodnoty.")
    fun opt(id: String): Double? = numbers[id]
    fun choice(id: String): Int = num(id).toInt()
    fun text(id: String): String = texts[id].orEmpty()
    fun positive(id: String, label: String = id): Double =
        num(id).also { if (it <= 0) throw CalcException("$label musí byť väčšie ako 0.") }
}

class Mode(val label: String, val fields: List<Field>, val schematic: Schematic? = null, val solve: (Values) -> Result)

class Calculator(
    val id: String,
    val title: String,
    val description: String,
    val formula: String,
    val modes: List<Mode>,
    val keywords: String = "",
)

/** Zápis kroku „vzorec = dosadenie = výsledok“. */
fun step(formula: String, substitution: String, result: String) = "$formula = $substitution = $result"

fun eng(v: Double, unit: String) = Num.eng(v, unit)
fun plain(v: Double, unit: String = "", digits: Int = 4) = Num.plain(v, unit, digits)

fun calc(
    id: String, title: String, description: String, formula: String, keywords: String = "",
    fields: List<Field>, schematic: Schematic? = null, solve: (Values) -> Result,
) = Calculator(id, title, description, formula, listOf(Mode("", fields, schematic, solve)), keywords)
