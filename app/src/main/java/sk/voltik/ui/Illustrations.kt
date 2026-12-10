package sk.voltik.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.PI
import kotlin.math.sin

/**
 * Farebné ilustrácie súčiastok a pomôcok pre zoznamy (vlastná kresba, vektorovo).
 * Farby sú súčasťou obrázka ako pri bitmapovej ikone, preto nie sú z témy.
 */
enum class Art {
    RESISTOR, RESISTOR_PAIR, SMD, CODED_COIL, COIL, CERAMIC_CAP, CAP_PAIR, ELECTROLYTIC, LED, OPAMP, TIMER_555, CHIP, TO220, HEATSINK,
    BATTERY, PCB, OMEGA, XC, FILTER, SINE, DECIBEL, THERMO, GAUGE, BOLT, CABLE, CABLE3, BREAKER, RCD, SOCKET, SWITCH, MOTOR, METER,
    CLOCK, DROP, SHIELD, STAR_DELTA, MULTIMETER, DIODE, BOOK, WARNING, QUIZ, TABLE,
}

private val Lead = Color(0xFF9AA3AD)
private val Ink = Color(0xFF1B1F24)
private val Beige = Color(0xFFE7C98F)
private val BeigeDark = Color(0xFFC9A45F)
private val Copper = Color(0xFFD9822B)
private val CopperDark = Color(0xFF9C5513)
private val Orange = Color(0xFFF08A24)
private val Red = Color(0xFFE53935)
private val Yellow = Color(0xFFFFC928)
private val Green = Color(0xFF2E9E57)
private val PcbGreen = Color(0xFF1F7A45)
private val Blue = Color(0xFF1E63D6)
private val Gray = Color(0xFFB8C0C8)
private val White = Color(0xFFFFFFFF)
private val Brown = Color(0xFF8B5A2B)

@Composable
fun ArtIcon(art: Art, size: Dp = 40.dp) {
    val measurer = rememberTextMeasurer()
    Canvas(Modifier.size(size)) {
        val k = this.size.width / 48f
        fun o(x: Float, y: Float) = Offset(x * k, y * k)
        fun sz(w: Float, h: Float) = Size(w * k, h * k)
        fun line(c: Color, x1: Float, y1: Float, x2: Float, y2: Float, w: Float = 2.2f) = drawLine(c, o(x1, y1), o(x2, y2), w * k, StrokeCap.Round)
        fun rrect(c: Color, x: Float, y: Float, w: Float, h: Float, r: Float) = drawRoundRect(c, o(x, y), sz(w, h), CornerRadius(r * k))
        fun rrect(b: Brush, x: Float, y: Float, w: Float, h: Float, r: Float) = drawRoundRect(b, o(x, y), sz(w, h), CornerRadius(r * k))
        fun circle(c: Color, x: Float, y: Float, r: Float) = drawCircle(c, r * k, o(x, y))
        fun text(t: String, x: Float, y: Float, sp: Float, c: Color, bold: Boolean = true) {
            val layout = measurer.measure(t, TextStyle(fontSize = (sp * k / density / fontScale).sp, fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal, color = c))
            drawText(layout, topLeft = Offset(x * k - layout.size.width / 2f, y * k - layout.size.height / 2f))
        }
        fun shine(top: Color, bottom: Color) = Brush.verticalGradient(listOf(top, bottom))

        // Šikmý axiálny diel (rezistor, cievka) s pásmi.
        fun axial(cx: Float, cy: Float, body: Color, edge: Color, bands: List<Color>, len: Float = 22f) = rotate(-35f, o(cx, cy)) {
            line(Lead, cx - 22f, cy, cx + 22f, cy, 2f)
            rrect(shine(body, edge), cx - len / 2, cy - 5.5f, len, 11f, 5f)
            bands.forEachIndexed { i, b -> drawRect(b, o(cx - len / 2 + 5f + i * 3.6f + if (i == bands.lastIndex && bands.size > 3) 2f else 0f, cy - 5.5f), sz(2.2f, 11f)) }
        }
        fun disc(cx: Float, cy: Float, r: Float, label: String) {
            line(Lead, cx - 4f, cy + r - 2f, cx - 6f, 46f, 1.8f); line(Lead, cx + 4f, cy + r - 2f, cx + 6f, 46f, 1.8f)
            drawCircle(shine(Color(0xFFFFA64D), Color(0xFFD86A0C)), r * k, o(cx, cy))
            text(label, cx, cy, r * 0.75f, Color(0xFF5A2600))
        }
        fun dip(label: String?, pins: Int = 4, glyph: (DrawScope.() -> Unit)? = null) {
            for (i in 0 until pins) { val x = 12f + i * 24f / (pins - 1); rrect(Gray, x - 1.4f, 10f, 2.8f, 5f, 0.8f); rrect(Gray, x - 1.4f, 33f, 2.8f, 5f, 0.8f) }
            rrect(shine(Color(0xFF3A3F46), Ink), 7f, 14f, 34f, 20f, 3f)
            circle(Color(0xFF555B63), 11f, 18f, 1.4f)
            label?.let { text(it, 24f, 24f, 8f, White) }
            glyph?.invoke(this)
        }

        when (art) {
            Art.RESISTOR -> axial(24f, 24f, Beige, BeigeDark, listOf(Brown, Ink, Red, Color(0xFFC9A227)))
            Art.RESISTOR_PAIR -> { axial(20f, 18f, Beige, BeigeDark, listOf(Red, Red, Brown, Color(0xFFC9A227))); axial(28f, 31f, Beige, BeigeDark, listOf(Yellow, Color(0xFF7B1FA2), Red, Color(0xFFC9A227))) }
            Art.SMD -> { rrect(Gray, 6f, 16f, 6f, 16f, 1.5f); rrect(Gray, 36f, 16f, 6f, 16f, 1.5f); rrect(shine(Color(0xFF34383E), Ink), 11f, 15f, 26f, 18f, 2f); text("103", 24f, 24f, 9f, White) }
            Art.CODED_COIL -> axial(24f, 24f, Color(0xFF5FB3A1), Color(0xFF2F7F6E), listOf(Brown, Ink, Red, Color(0xFFC0C0C0)))
            Art.COIL -> {
                rrect(shine(Color(0xFFE9EEF3), Color(0xFFB9C3CD)), 8f, 21f, 32f, 6f, 3f)
                for (i in 0 until 7) drawOval(if (i % 2 == 0) Copper else CopperDark, o(9.5f + i * 4.3f, 12f), sz(4f, 24f), style = Stroke(2.4f * k))
                line(Copper, 6f, 34f, 9.5f, 30f); line(Copper, 42f, 34f, 38.5f, 30f)
            }
            Art.CERAMIC_CAP -> disc(24f, 18f, 11f, "104")
            Art.CAP_PAIR -> { disc(17f, 16f, 9f, "22"); disc(31f, 20f, 9f, "47") }
            Art.ELECTROLYTIC -> {
                line(Lead, 20f, 38f, 20f, 46f, 1.8f); line(Lead, 28f, 38f, 28f, 46f, 1.8f)
                rrect(Brush.horizontalGradient(listOf(Color(0xFF1546A8), Color(0xFF3D7BF0), Color(0xFF103A8C))), 13f, 6f, 22f, 33f, 4f)
                drawRect(Color(0xFFB9CCF5), o(29f, 6f), sz(4f, 33f)); text("−", 31f, 22f, 7f, Ink)
                rrect(Gray, 13f, 6f, 22f, 4f, 2f)
            }
            Art.LED -> {
                line(Lead, 20f, 30f, 20f, 46f, 1.8f); line(Lead, 28f, 30f, 28f, 42f, 1.8f)
                rrect(Color(0xFFC62828), 13f, 28f, 22f, 4f, 1f)
                val dome = Path().apply { moveTo(15f * k, 29f * k); lineTo(15f * k, 16f * k); arcTo(androidx.compose.ui.geometry.Rect(15f * k, 7f * k, 33f * k, 25f * k), 180f, 180f, false); lineTo(33f * k, 29f * k); close() }
                drawPath(dome, Brush.radialGradient(listOf(Color(0xFFFF8A80), Red, Color(0xFFB71C1C)), center = o(21f, 13f), radius = 18f * k))
                drawOval(Color(0x88FFFFFF), o(18f, 11f), sz(4f, 8f))
            }
            Art.OPAMP -> dip(null) { val p = Path().apply { moveTo(18f * k, 18f * k); lineTo(18f * k, 30f * k); lineTo(31f * k, 24f * k); close() }; drawPath(p, White, style = Stroke(1.8f * k)); text("+", 21f, 27f, 5f, White); text("−", 21f, 21f, 5f, White) }
            Art.TIMER_555 -> dip("555")
            Art.CHIP -> dip("ADC")
            Art.TO220 -> {
                rrect(shine(Color(0xFFDDE2E8), Color(0xFF9AA4AE)), 12f, 4f, 24f, 14f, 2f); circle(Color(0xFF6B747D), 24f, 10f, 3f)
                rrect(shine(Color(0xFF3A3F46), Ink), 12f, 16f, 24f, 18f, 2f); text("317", 24f, 25f, 7f, White)
                listOf(17f, 24f, 31f).forEach { line(Lead, it, 34f, it, 46f, 2.4f) }
            }
            Art.HEATSINK -> {
                for (i in 0 until 6) rrect(shine(Color(0xFFE3E8EE), Color(0xFF8E99A4)), 6f + i * 6.4f, 6f, 4f, 28f, 1f)
                rrect(Color(0xFF9AA4AE), 5f, 30f, 38f, 6f, 1.5f); rrect(shine(Color(0xFF3A3F46), Ink), 15f, 33f, 18f, 11f, 2f)
            }
            Art.BATTERY -> {
                rrect(Gray, 20f, 4f, 8f, 4f, 1f)
                rrect(Brush.horizontalGradient(listOf(Color(0xFF1B5E20), Color(0xFF43A047), Color(0xFF1B5E20))), 13f, 7f, 22f, 37f, 4f)
                rrect(Brush.horizontalGradient(listOf(Ink, Color(0xFF4A5058), Ink)), 13f, 28f, 22f, 16f, 4f)
                text("+", 24f, 17f, 12f, White)
            }
            Art.PCB -> {
                rotate(-20f, o(24f, 24f)) {
                    rrect(shine(Color(0xFF2FA866), PcbGreen), 4f, 11f, 40f, 26f, 2.5f)
                    line(Color(0xFFE8C46A), 9f, 18f, 39f, 18f, 1.6f); line(Color(0xFFE8C46A), 9f, 30f, 20f, 30f, 1.6f); line(Color(0xFFE8C46A), 20f, 30f, 26f, 24f, 1.6f); line(Color(0xFFE8C46A), 26f, 24f, 39f, 24f, 1.6f)
                    listOf(9f to 18f, 39f to 18f, 9f to 30f, 39f to 24f).forEach { (x, y) -> circle(Color(0xFFF2D27E), x, y, 2.2f) }
                    rrect(Beige, 15f, 15.5f, 12f, 5f, 2.5f); drawRect(Red, o(18f, 15.5f), sz(1.6f, 5f)); drawRect(Red, o(21f, 15.5f), sz(1.6f, 5f))
                }
            }
            Art.OMEGA -> text("Ω", 24f, 24f, 34f, Blue)
            Art.XC -> { text("X", 20f, 22f, 30f, Color(0xFFE0A100)); text("c", 33f, 31f, 14f, Color(0xFFB07D00)) }
            Art.FILTER -> {
                line(Ink, 8f, 6f, 8f, 42f, 2f); line(Ink, 8f, 42f, 44f, 42f, 2f)
                val p = Path().apply { moveTo(8f * k, 40f * k); cubicTo(12f * k, 16f * k, 20f * k, 12f * k, 44f * k, 12f * k) }
                drawPath(p, Blue, style = Stroke(2.8f * k, cap = StrokeCap.Round))
            }
            Art.SINE, Art.DECIBEL -> {
                line(Gray, 4f, 24f, 44f, 24f, 1.4f)
                val p = Path().apply { for (i in 0..80) { val x = 4f + i * 0.5f; val y = 24f - 14f * sin(i / 80.0 * 4 * PI).toFloat(); if (i == 0) moveTo(x * k, y * k) else lineTo(x * k, y * k) } }
                drawPath(p, if (art == Art.SINE) Blue else Color(0xFF7E57C2), style = Stroke(2.8f * k, cap = StrokeCap.Round))
                if (art == Art.DECIBEL) { rrect(Color(0xFF7E57C2), 26f, 30f, 20f, 14f, 4f); text("dB", 36f, 37f, 10f, White) }
            }
            Art.THERMO -> {
                rrect(shine(Color(0xFFF1F4F7), Color(0xFFC3CBD3)), 19f, 4f, 10f, 30f, 5f); circle(Color(0xFFC3CBD3), 24f, 37f, 8f)
                circle(Red, 24f, 37f, 5.5f); rrect(Red, 22f, 14f, 4f, 22f, 2f)
                for (i in 0 until 4) line(Ink, 29f, 10f + i * 5f, 32f, 10f + i * 5f, 1.2f)
            }
            Art.GAUGE -> {
                drawArc(Brush.sweepGradient(listOf(Green, Yellow, Red, Green), o(24f, 28f)), 180f, 180f, false, o(6f, 10f), sz(36f, 36f), style = Stroke(5f * k, cap = StrokeCap.Round))
                line(Ink, 24f, 28f, 34f, 17f, 2.6f); circle(Ink, 24f, 28f, 3f); text("mA", 24f, 39f, 8f, Ink)
            }
            Art.BOLT -> {
                val p = Path().apply { moveTo(27f * k, 3f * k); lineTo(10f * k, 27f * k); lineTo(22f * k, 27f * k); lineTo(18f * k, 45f * k); lineTo(38f * k, 19f * k); lineTo(26f * k, 19f * k); close() }
                drawPath(p, shine(Color(0xFFFFE066), Color(0xFFF5A300))); drawPath(p, Color(0xFFB57600), style = Stroke(1.2f * k))
            }
            Art.CABLE, Art.CABLE3 -> {
                val cols = if (art == Art.CABLE) listOf(Color(0xFFD9822B)) else listOf(Brown, Blue, Yellow)
                rrect(shine(Color(0xFFF1F3F5), Color(0xFFC5CCD3)), 4f, 17f, 22f, 14f, 6f)
                cols.forEachIndexed { i, c ->
                    val y = if (cols.size == 1) 24f else 18.5f + i * 5.5f
                    rrect(c, 24f, y - 2.4f, 14f, 4.8f, 2.4f); line(Copper, 38f, y, 44f, y, 2.6f)
                }
                if (cols.size == 3) drawRect(Green, o(28f, 27.6f), sz(2f, 4.8f))
            }
            Art.BREAKER, Art.RCD -> {
                rrect(shine(White, Color(0xFFD5DBE1)), 12f, 4f, 24f, 40f, 3f); drawRoundRect(Color(0xFFAEB7C0), o(12f, 4f), sz(24f, 40f), CornerRadius(3f * k), style = Stroke(1.2f * k))
                rrect(if (art == Art.BREAKER) Blue else Color(0xFF424A53), 18f, 12f, 12f, 12f, 2f); rrect(White, 21f, 14f, 6f, 5f, 1f)
                if (art == Art.BREAKER) text("C16", 24f, 33f, 8f, Ink) else { rrect(Yellow, 20f, 29f, 8f, 6f, 1.5f); text("T", 24f, 32f, 6f, Ink) }
            }
            Art.SOCKET -> {
                rrect(shine(White, Color(0xFFD5DBE1)), 5f, 5f, 38f, 38f, 8f); drawRoundRect(Color(0xFFAEB7C0), o(5f, 5f), sz(38f, 38f), CornerRadius(8f * k), style = Stroke(1.2f * k))
                circle(Color(0xFFE9EDF1), 24f, 24f, 13f); circle(Ink, 18.5f, 25f, 2.4f); circle(Ink, 29.5f, 25f, 2.4f); rrect(Gray, 22.5f, 11f, 3f, 5f, 1f)
            }
            Art.SWITCH -> {
                rrect(shine(White, Color(0xFFD5DBE1)), 5f, 5f, 38f, 38f, 8f); drawRoundRect(Color(0xFFAEB7C0), o(5f, 5f), sz(38f, 38f), CornerRadius(8f * k), style = Stroke(1.2f * k))
                rrect(shine(Color(0xFFFFFFFF), Color(0xFFE1E6EB)), 13f, 11f, 22f, 26f, 4f); drawRoundRect(Color(0xFFAEB7C0), o(13f, 11f), sz(22f, 26f), CornerRadius(4f * k), style = Stroke(1f * k))
                rrect(Green, 22f, 14f, 4f, 2f, 1f)
            }
            Art.MOTOR -> {
                rrect(Gray, 36f, 22f, 10f, 4f, 2f)
                rrect(shine(Color(0xFF5C8DF0), Color(0xFF1E4FB5)), 6f, 12f, 31f, 24f, 4f)
                for (i in 0 until 5) line(Color(0x553C6BD0), 10f + i * 5.5f, 13f, 10f + i * 5.5f, 35f, 1.6f)
                rrect(Color(0xFF424A53), 4f, 36f, 35f, 5f, 1.5f); rrect(Color(0xFF8E99A4), 14f, 6f, 12f, 7f, 1.5f)
            }
            Art.METER -> {
                rrect(shine(Color(0xFFF1F4F7), Color(0xFFC3CBD3)), 7f, 4f, 34f, 40f, 4f)
                rrect(Ink, 11f, 9f, 26f, 11f, 2f); text("kWh", 24f, 14.5f, 6f, Color(0xFF7CFF9B))
                circle(Color(0xFF9AA4AE), 24f, 31f, 7f); drawRect(Red, o(17f, 30f), sz(14f, 2f))
            }
            Art.CLOCK -> {
                circle(Color(0xFFB71C1C), 24f, 25f, 19f); circle(White, 24f, 25f, 15.5f)
                line(Ink, 24f, 25f, 24f, 14f, 2.6f); line(Red, 24f, 25f, 32f, 29f, 2f); circle(Ink, 24f, 25f, 2f)
            }
            Art.DROP -> {
                val p = Path().apply { moveTo(24f * k, 4f * k); cubicTo(30f * k, 14f * k, 38f * k, 22f * k, 38f * k, 30f * k); cubicTo(38f * k, 38f * k, 32f * k, 44f * k, 24f * k, 44f * k); cubicTo(16f * k, 44f * k, 10f * k, 38f * k, 10f * k, 30f * k); cubicTo(10f * k, 22f * k, 18f * k, 14f * k, 24f * k, 4f * k); close() }
                drawPath(p, shine(Color(0xFF6EC6FF), Color(0xFF1565C0))); text("IP", 24f, 32f, 10f, White)
            }
            Art.SHIELD -> {
                val p = Path().apply { moveTo(24f * k, 4f * k); lineTo(40f * k, 10f * k); lineTo(40f * k, 22f * k); cubicTo(40f * k, 33f * k, 33f * k, 40f * k, 24f * k, 45f * k); cubicTo(15f * k, 40f * k, 8f * k, 33f * k, 8f * k, 22f * k); lineTo(8f * k, 10f * k); close() }
                drawPath(p, shine(Color(0xFF4F86F7), Color(0xFF1B47A8)))
                drawRoundRect(White, o(16f, 16f), sz(16f, 16f), CornerRadius(2f * k), style = Stroke(2f * k)); drawRoundRect(White, o(20f, 20f), sz(8f, 8f), CornerRadius(1f * k), style = Stroke(2f * k))
            }
            Art.STAR_DELTA -> {
                val tri = Path().apply { moveTo(24f * k, 6f * k); lineTo(43f * k, 40f * k); lineTo(5f * k, 40f * k); close() }
                drawPath(tri, Color(0xFFE0A100), style = Stroke(2.8f * k)); line(Blue, 24f, 28f, 24f, 6f, 2.8f); line(Blue, 24f, 28f, 43f, 40f, 2.8f); line(Blue, 24f, 28f, 5f, 40f, 2.8f)
                listOf(24f to 6f, 43f to 40f, 5f to 40f).forEach { (x, y) -> circle(Ink, x, y, 2.6f) }; circle(Blue, 24f, 28f, 2.6f)
            }
            Art.MULTIMETER -> {
                rrect(shine(Color(0xFFFFD54F), Color(0xFFF5A300)), 9f, 3f, 30f, 42f, 5f); rrect(Ink, 13f, 7f, 22f, 10f, 2f); text("1.234", 24f, 12f, 6.5f, Color(0xFF7CFF9B))
                circle(Color(0xFF424A53), 24f, 27f, 6.5f); line(White, 24f, 27f, 24f, 21.5f, 1.6f)
                circle(Red, 17f, 39.5f, 2.2f); circle(Ink, 31f, 39.5f, 2.2f)
            }
            Art.DIODE -> {
                rotate(-35f, o(24f, 24f)) {
                    line(Lead, 2f, 24f, 46f, 24f, 2f); rrect(shine(Color(0xFF4A5058), Ink), 13f, 19f, 22f, 10f, 3f); drawRect(Color(0xFFD5DBE1), o(29f, 19f), sz(2.6f, 10f))
                }
            }
            Art.BOOK -> {
                rrect(shine(Color(0xFF2F6FE0), Color(0xFF1B47A8)), 9f, 5f, 30f, 38f, 3f); rrect(Color(0xFFEEF2F7), 12f, 38f, 27f, 4f, 1f)
                text("Aa", 25f, 20f, 11f, White, bold = false)
            }
            Art.WARNING -> {
                val p = Path().apply { moveTo(24f * k, 5f * k); lineTo(45f * k, 42f * k); lineTo(3f * k, 42f * k); close() }
                drawPath(p, Yellow); drawPath(p, Ink, style = Stroke(2.4f * k)); text("!", 24f, 30f, 18f, Ink)
            }
            Art.QUIZ -> {
                rrect(shine(Color(0xFF9C7BEA), Color(0xFF6A43C9)), 5f, 5f, 38f, 30f, 8f)
                val tail = Path().apply { moveTo(14f * k, 34f * k); lineTo(12f * k, 44f * k); lineTo(24f * k, 34f * k); close() }
                drawPath(tail, Color(0xFF6A43C9)); text("?", 24f, 20f, 20f, White)
            }
            Art.TABLE -> {
                rrect(White, 6f, 8f, 36f, 32f, 3f); drawRoundRect(Color(0xFF9AA4AE), o(6f, 8f), sz(36f, 32f), CornerRadius(3f * k), style = Stroke(1.4f * k))
                rrect(Blue, 6f, 8f, 36f, 8f, 3f); drawRect(Blue, o(6f, 12f), sz(36f, 4f))
                listOf(24f, 32f).forEach { line(Color(0xFFC3CBD3), 6f, it, 42f, it, 1.2f) }; line(Color(0xFFC3CBD3), 20f, 16f, 20f, 40f, 1.2f)
            }
        }
    }
}

/** Ktorý obrázok patrí ku ktorej položke (id z katalógu), inak podľa skupiny. */
fun artFor(id: String, group: String): Art = arts[id] ?: when (group) {
    "Ťahák" -> Art.BOOK
    "Bezpečnosť" -> Art.WARNING
    "Testy" -> Art.QUIZ
    "Elektroinštalácie" -> Art.BREAKER
    else -> Art.TABLE
}

private val arts = mapOf(
    "ohm" to Art.OMEGA, "energia" to Art.BOLT, "rezistory" to Art.RESISTOR_PAIR, "kondenzatory" to Art.CAP_PAIR, "cievky" to Art.COIL,
    "delic" to Art.PCB, "delic-prudu" to Art.PCB, "pomer" to Art.RESISTOR_PAIR, "zdroj" to Art.BATTERY, "mostik" to Art.PCB,
    "y-delta" to Art.STAR_DELTA, "odpor-vodica" to Art.CABLE,
    "reaktancia" to Art.XC, "filtre" to Art.FILTER, "nabijanie-kondenzatora" to Art.ELECTROLYTIC, "led-rezistor" to Art.LED,
    "operacny-zosilnovac" to Art.OPAMP, "lm317" to Art.TO220, "ne555" to Art.TIMER_555, "chladic" to Art.HEATSINK, "zivotnost-baterie" to Art.BATTERY,
    "vzduchova-cievka" to Art.COIL, "sirka-cesty-dps" to Art.PCB,
    "frekvencia" to Art.SINE, "adc" to Art.CHIP, "decibely" to Art.DECIBEL, "pt100" to Art.THERMO, "prudova-slucka" to Art.GAUGE, "efektivna-hodnota" to Art.SINE,
    "prud-istic" to Art.BREAKER, "prierez" to Art.CABLE3, "ubytok" to Art.CABLE, "prud-n" to Art.CABLE3, "kontrola-istenia" to Art.BREAKER,
    "charakteristika" to Art.BREAKER, "motor" to Art.MOTOR, "motor-y-d" to Art.STAR_DELTA, "spotreba" to Art.METER, "vypinaci-cas" to Art.CLOCK, "moment" to Art.MOTOR,
    "farebny-kod" to Art.RESISTOR, "smd" to Art.SMD, "kody-kondenzatorov" to Art.CERAMIC_CAP, "kody-cievok" to Art.CODED_COIL, "ip" to Art.DROP,
    "diag-rezistor" to Art.MULTIMETER, "diag-dioda" to Art.DIODE, "diag-istic" to Art.BREAKER, "diag-chranic" to Art.RCD, "diag-zasuvka" to Art.SOCKET,
    "rady-e" to Art.RESISTOR, "farby-vodicov" to Art.CABLE3, "siete" to Art.CABLE3, "triedy-ochrany" to Art.SHIELD, "kupelna" to Art.DROP,
    "vypinace" to Art.SWITCH, "zasuvka" to Art.SOCKET, "bezpecnost" to Art.WARNING,
)

