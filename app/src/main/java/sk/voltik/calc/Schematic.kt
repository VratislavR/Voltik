package sk.voltik.calc

/**
 * Schéma zapojenia ako dáta (mriežka w × h jednotiek). Súčiastka má dĺžku 2 jednotky a stred v (x, y);
 * dlaždica s hodnotou má stred v (x, y) a id poľa alebo kľúč výstupu.
 */
data class Schematic(val w: Float, val h: Float, val parts: List<Part>, val tiles: List<Tile>)

data class Tile(val id: String, val x: Float, val y: Float, val label: String)

enum class Symbol { RESISTOR, CAPACITOR, INDUCTOR, SOURCE, LED }

sealed interface Part {
    data class Wire(val points: List<Pair<Float, Float>>) : Part
    data class Comp(val symbol: Symbol, val x: Float, val y: Float, val vertical: Boolean) : Part
    data class Dot(val x: Float, val y: Float) : Part
    data class Terminal(val x: Float, val y: Float) : Part
}

/** Malé DSL: wire(0f to 0f, 2f to 0f), comp(RESISTOR, 3f, 1f, vertical = true)… */
class SchematicBuilder {
    val parts = mutableListOf<Part>()
    val tiles = mutableListOf<Tile>()
    fun wire(vararg p: Pair<Float, Float>) { parts += Part.Wire(p.toList()) }
    fun comp(s: Symbol, x: Float, y: Float, vertical: Boolean = false) { parts += Part.Comp(s, x, y, vertical) }
    fun dot(x: Float, y: Float) { parts += Part.Dot(x, y) }
    fun terminal(x: Float, y: Float) { parts += Part.Terminal(x, y) }
    fun tile(id: String, x: Float, y: Float, label: String = id) { tiles += Tile(id, x, y, label) }
}

fun schematic(w: Float, h: Float, block: SchematicBuilder.() -> Unit) =
    SchematicBuilder().apply(block).let { Schematic(w, h, it.parts, it.tiles) }

/** Schémy kalkulačiek 1.1. Rozloženie je navrhnuté pre šírku telefónu (≈ 33 dp na jednotku). */
object Schematics {
    val ohm = schematic(10f, 6.5f) {
        comp(Symbol.SOURCE, 3f, 3.5f, vertical = true); comp(Symbol.RESISTOR, 7f, 3.5f, vertical = true)
        wire(3f to 2.5f, 3f to 1.2f, 7f to 1.2f, 7f to 2.5f); wire(3f to 4.5f, 3f to 5.8f, 7f to 5.8f, 7f to 4.5f)
        tile("U", 1.3f, 3.5f); tile("R", 8.7f, 3.5f); tile("I", 5f, 1.2f); tile("P", 5f, 3.5f)
    }

    private val ys = listOf(1.6f, 4.0f, 6.4f, 8.8f)

    fun series(symbol: Symbol, sym: String) = schematic(11f, 10.4f) {
        terminal(2.5f, 0.2f); wire(2.5f to 0.2f, 2.5f to 0.6f)
        ys.forEachIndexed { i, y ->
            comp(symbol, 2.5f, y, vertical = true); tile("x${i + 1}", 5.2f, y, "$sym${i + 1}")
            if (i < 3) wire(2.5f to y + 1f, 2.5f to ys[i + 1] - 1f)
        }
        wire(2.5f to 9.8f, 2.5f to 10.2f); terminal(2.5f, 10.2f)
        tile("total", 8.9f, 5.2f, sym)
    }

    fun parallel(symbol: Symbol, sym: String) = schematic(11f, 10.4f) {
        terminal(1.2f, 0.2f); wire(1.2f to 0.2f, 1.2f to ys.last()); wire(5.8f to ys.first(), 5.8f to 10.2f); terminal(5.8f, 10.2f)
        ys.forEachIndexed { i, y ->
            comp(symbol, 3.5f, y); wire(1.2f to y, 2.5f to y); wire(4.5f to y, 5.8f to y); dot(1.2f, y); dot(5.8f, y)
            tile("x${i + 1}", 7.6f, y, "$sym${i + 1}")
        }
        tile("total", 9.8f, 5.2f, sym)
    }

    fun divider(withLoad: Boolean) = schematic(11.2f, 9f) {
        comp(Symbol.SOURCE, 1.5f, 4.5f, vertical = true)
        wire(1.5f to 3.5f, 1.5f to 0.8f, 5f to 0.8f, 5f to 1.3f)
        comp(Symbol.RESISTOR, 5f, 2.3f, vertical = true); wire(5f to 3.3f, 5f to 4.3f); dot(5f, 3.8f)
        comp(Symbol.RESISTOR, 5f, 5.3f, vertical = true); wire(5f to 6.3f, 5f to 8.2f)
        wire(1.5f to 5.5f, 1.5f to 8.2f, 8.5f to 8.2f)
        if (withLoad) {
            wire(5f to 3.8f, 8.5f to 3.8f, 8.5f to 4.3f); comp(Symbol.RESISTOR, 8.5f, 5.3f, vertical = true)
            wire(8.5f to 6.3f, 8.5f to 8.2f); dot(5f, 8.2f); tile("RL", 9.9f, 6.6f, "RL")
        } else {
            wire(5f to 3.8f, 8.5f to 3.8f); terminal(8.5f, 3.8f); terminal(8.5f, 8.2f)
        }
        tile("U", 3.25f, 3.0f); tile("R1", 7f, 1.9f); tile("R2", 3.25f, 6.6f); tile("U2", 9.9f, 2.6f, "U₂")
    }

    val currentDivider = schematic(11f, 7f) {
        terminal(0.4f, 1f); terminal(0.4f, 6f); wire(0.4f to 1f, 7.5f to 1f, 7.5f to 2.5f); wire(0.4f to 6f, 7.5f to 6f, 7.5f to 4.5f)
        wire(3.5f to 1f, 3.5f to 2.5f); wire(3.5f to 4.5f, 3.5f to 6f); dot(3.5f, 1f); dot(3.5f, 6f)
        comp(Symbol.RESISTOR, 3.5f, 3.5f, vertical = true); comp(Symbol.RESISTOR, 7.5f, 3.5f, vertical = true)
        tile("I", 1.5f, 3.5f); tile("R1", 5.5f, 2.7f); tile("I1", 5.5f, 4.4f, "I₁"); tile("R2", 9.6f, 2.7f); tile("I2", 9.6f, 4.4f, "I₂")
    }

    val source = schematic(11f, 7.2f) {
        comp(Symbol.SOURCE, 1.5f, 4f, vertical = true); wire(1.5f to 3f, 1.5f to 1f, 3f to 1f)
        comp(Symbol.RESISTOR, 4f, 1f); wire(5f to 1f, 8f to 1f, 8f to 3f)
        comp(Symbol.RESISTOR, 8f, 4f, vertical = true); wire(8f to 5f, 8f to 6.6f, 1.5f to 6.6f, 1.5f to 5f)
        tile("U0", 3.3f, 4f, "U₀"); tile("Ri", 4f, 2.4f, "Rᵢ"); tile("RL", 9.8f, 4f, "Rz"); tile("I", 6.5f, 1f); tile("U", 6f, 4f)
    }

    fun bridge(diagonal: Boolean) = schematic(11.5f, 9f) {
        comp(Symbol.SOURCE, 1f, 4.5f, vertical = true); wire(1f to 3.5f, 1f to 0.8f, 8.3f to 0.8f); wire(1f to 5.5f, 1f to 8.2f, 8.3f to 8.2f)
        listOf(4.5f, 8.3f).forEach { x ->
            wire(x to 0.8f, x to 1.5f); comp(Symbol.RESISTOR, x, 2.5f, vertical = true); wire(x to 3.5f, x to 5.5f)
            comp(Symbol.RESISTOR, x, 6.5f, vertical = true); wire(x to 7.5f, x to 8.2f); terminal(x, 4.5f)
        }
        dot(4.5f, 0.8f); dot(4.5f, 8.2f)
        tile("R1", 6.4f, 2.5f); tile("R2", 6.4f, 6.5f); tile("R3", 10.2f, 2.5f)
        if (diagonal) { tile("U", 2.75f, 4.5f); tile("R4", 10.2f, 6.5f); tile("UAB", 6.4f, 4.5f, "U_AB") }
        else tile("Rx", 10.2f, 6.5f)
    }

    /** Článok filtra: pozdĺžna súčiastka hore, priečna k spoločnému vodiču. Výstup vpravo. */
    fun filter(series: Symbol, seriesId: String, shunt: Symbol, shuntId: String) = schematic(11f, 7f) {
        terminal(0.5f, 1.2f); wire(0.5f to 1.2f, 2.5f to 1.2f); comp(series, 3.5f, 1.2f); wire(4.5f to 1.2f, 10.5f to 1.2f); terminal(10.5f, 1.2f)
        dot(7f, 1.2f); wire(7f to 1.2f, 7f to 2.6f); comp(shunt, 7f, 3.6f, vertical = true); wire(7f to 4.6f, 7f to 6f); dot(7f, 6f)
        terminal(0.5f, 6f); wire(0.5f to 6f, 10.5f to 6f); terminal(10.5f, 6f)
        tile(seriesId, 3.5f, 2.9f); tile("fc", 3.5f, 4.7f, "f_c"); tile(shuntId, 9.2f, 3.6f)
    }

    /** Zdroj, rezistor hore a súčiastka vpravo (nabíjanie C, LED). */
    fun sourceRAnd(symbol: Symbol, id: String, label: String = id) = schematic(11f, 7f) {
        comp(Symbol.SOURCE, 3f, 3.6f, vertical = true); wire(3f to 2.6f, 3f to 1.2f, 4.5f to 1.2f); comp(Symbol.RESISTOR, 5.5f, 1.2f)
        wire(6.5f to 1.2f, 8f to 1.2f, 8f to 2.6f); comp(symbol, 8f, 3.6f, vertical = true); wire(8f to 4.6f, 8f to 6f, 3f to 6f, 3f to 4.6f)
        tile("U", 1.2f, 3.6f); tile("R", 5.5f, 2.6f); tile(id, 9.8f, 3.6f, label)
    }
}
