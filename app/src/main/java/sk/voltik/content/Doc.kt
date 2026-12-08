package sk.voltik.content

/** Jednoduchý dokument: tabuľky, lekcie aj kapitoly ťaháku sa zobrazujú rovnakým rendererom. */
sealed interface Block {
    data class Heading(val text: String) : Block
    data class Para(val text: String) : Block
    data class Bullets(val items: List<String>) : Block
    data class Table(val header: List<String>, val rows: List<List<String>>) : Block
    data class Warning(val text: String) : Block
}

data class Doc(val blocks: List<Block>)

/** Minimálny Markdown: nadpisy, odseky, odrážky, tabuľky, citácie (⚠). Tučné písmo **…** rieši až UI. */
object Markdown {
    fun parse(md: String): Doc {
        val blocks = mutableListOf<Block>()
        val lines = md.lines()
        var i = 0
        while (i < lines.size) {
            val line = lines[i].trimEnd()
            val t = line.trim()
            when {
                t.isEmpty() || t == "---" -> i++
                t.startsWith("#") -> { blocks += Block.Heading(t.trimStart('#').trim()); i++ }
                t.startsWith("|") -> {
                    val rows = mutableListOf<List<String>>()
                    while (i < lines.size && lines[i].trim().startsWith("|")) {
                        val cells = lines[i].trim().trim('|').split("|").map { it.trim() }
                        if (!cells.all { it.matches(Regex(":?-+:?")) || it.isEmpty() }) rows += cells
                        i++
                    }
                    blocks += Block.Table(rows.first(), rows.drop(1))
                }
                t.startsWith(">") -> { blocks += Block.Warning(t.trimStart('>').trim()); i++ }
                t.startsWith("- ") || t.startsWith("* ") -> {
                    val items = mutableListOf<String>()
                    while (i < lines.size && lines[i].trim().let { it.startsWith("- ") || it.startsWith("* ") }) {
                        val indent = lines[i].takeWhile { it == ' ' }.length
                        items += (if (indent >= 2) "    ◦ " else "") + lines[i].trim().drop(2); i++
                    }
                    blocks += Block.Bullets(items)
                }
                else -> {
                    val sb = StringBuilder(t); i++
                    while (i < lines.size && lines[i].isNotBlank() && !lines[i].trim().let { it.startsWith("#") || it.startsWith("|") || it.startsWith("- ") || it.startsWith(">") || it == "---" }) {
                        sb.append(' ').append(lines[i].trim()); i++
                    }
                    blocks += Block.Para(sb.toString())
                }
            }
        }
        return Doc(blocks)
    }

    /** Rozdelí dokument na kapitoly podľa nadpisov „## “. Úvod pred prvou kapitolou sa zahodí. */
    fun chapters(md: String): List<Pair<String, Doc>> =
        md.split(Regex("(?m)^## ")).drop(1).map { part ->
            val title = part.lineSequence().first().trim()
            title to parse(part.substringAfter('\n'))
        }
}
