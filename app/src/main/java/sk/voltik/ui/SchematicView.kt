package sk.voltik.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.size
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.unit.sp
import sk.voltik.R
import sk.voltik.calc.Field
import sk.voltik.calc.Part
import sk.voltik.calc.Schematic
import sk.voltik.calc.Symbol
import sk.voltik.calc.Tile
import sk.voltik.core.Num
import sk.voltik.ui.theme.Spacing
import kotlin.math.roundToInt

enum class TileKind { INPUT, COMPUTED, EMPTY }

data class TileState(val label: String, val value: String, val kind: TileKind, val field: Field?)

/** Schéma zapojenia s dlaždicami hodnôt pri súčiastkach. Ťuknutím na zadávanú hodnotu sa otvorí úprava. */
@Composable
fun SchematicPanel(schematic: Schematic, state: (Tile) -> TileState, onEdit: (Field) -> Unit) {
    val line = MaterialTheme.colorScheme.onSurface
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val unit = maxWidth / schematic.w
        Canvas(Modifier.fillMaxWidth().height(unit * schematic.h)) { drawSchematic(schematic, size.width / schematic.w, line) }
        Layout(
            content = { schematic.tiles.forEach { t -> ValueTile(state(t), onEdit) } },
            modifier = Modifier.fillMaxWidth().height(unit * schematic.h),
        ) { measurables, constraints ->
            val loose = constraints.copy(minWidth = 0, minHeight = 0)
            val placeables = measurables.map { it.measure(loose) }
            val u = constraints.maxWidth / schematic.w
            layout(constraints.maxWidth, constraints.maxHeight) {
                placeables.forEachIndexed { i, p ->
                    val t = schematic.tiles[i]
                    // Dlaždica je vycentrovaná na svojom mieste, ale nikdy nevyjde mimo plochy.
                    val x = (t.x * u - p.width / 2f).roundToInt().coerceIn(0, (constraints.maxWidth - p.width).coerceAtLeast(0))
                    val y = (t.y * u - p.height / 2f).roundToInt().coerceIn(0, (constraints.maxHeight - p.height).coerceAtLeast(0))
                    p.place(x, y)
                }
            }
        }
    }
}

@Composable
private fun ValueTile(s: TileState, onEdit: (Field) -> Unit) {
    val c = MaterialTheme.colorScheme
    val (containerTarget, contentTarget) = when (s.kind) {
        TileKind.INPUT -> c.primary to c.onPrimary
        TileKind.COMPUTED -> c.secondaryContainer to c.onSecondaryContainer
        TileKind.EMPTY -> c.surfaceContainerLowest to c.onSurfaceVariant
    }
    // Dlaždica plynulo prefarbí, keď sa z nezadanej stane zadaná alebo vypočítaná.
    val container by androidx.compose.animation.animateColorAsState(containerTarget, label = "dlazdica")
    val content by androidx.compose.animation.animateColorAsState(contentTarget, label = "dlazdica-text")
    val editLabel = stringResource(R.string.edit_value)
    val description = "${s.label}: ${if (s.kind == TileKind.EMPTY) stringResource(R.string.not_set) else s.value}"
    val border = if (s.kind == TileKind.EMPTY || s.field == null) BorderStroke(1.dp, c.outline) else null
    val shape = MaterialTheme.shapes.small
    val body = @Composable {
        Column(Modifier.padding(horizontal = Spacing.s, vertical = Spacing.xs), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(s.label, style = MaterialTheme.typography.labelMedium, color = content)
            Text(s.value, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = content, textAlign = TextAlign.Center)
        }
    }
    if (s.field != null) {
        Surface(onClick = { onEdit(s.field) }, shape = shape, color = container, border = border,
            modifier = Modifier.clearAndSetSemantics { contentDescription = description; role = Role.Button; onClick(editLabel) { onEdit(s.field); true } }) { body() }
    } else {
        Surface(shape = shape, color = container, border = border, modifier = Modifier.clearAndSetSemantics { contentDescription = description }) { body() }
    }
}

/** Úprava hodnoty z dlaždice: rovnaké pravidlá ako textové pole (predpony, desatinná čiarka). */
@Composable
fun EditValueDialog(field: Field, initial: String, onDone: (String) -> Unit, onDismiss: () -> Unit) {
    var text by remember { mutableStateOf(initial) }
    val invalid = text.isNotBlank() && Num.parse(text, field.unit) == null
    val focus = remember { FocusRequester() }
    LaunchedEffect(Unit) { focus.requestFocus() }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(field.label) },
        text = {
            OutlinedTextField(
                value = text, onValueChange = { text = it }, singleLine = true, isError = invalid,
                suffix = { if (field.unit.isNotEmpty()) Text(field.unit) },
                supportingText = { Text(if (invalid) stringResource(R.string.invalid_number) else field.hint.ifEmpty { stringResource(R.string.input_hint) }) },
                keyboardOptions = KeyboardOptions(autoCorrectEnabled = false, imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { if (!invalid) onDone(text.trim()) }),
                modifier = Modifier.fillMaxWidth().focusRequester(focus),
            )
        },
        confirmButton = { TextButton(onClick = { onDone(text.trim()) }, enabled = !invalid) { Text(stringResource(R.string.ok)) } },
        dismissButton = {
            Row {
                if (initial.isNotBlank()) TextButton(onClick = { onDone("") }) { Text(stringResource(R.string.clear)) }
                TextButton(onClick = onDismiss) { Text(stringResource(R.string.cancel)) }
            }
        },
    )
}

fun DrawScope.drawSchematic(s: Schematic, u: Float, color: Color) {
    val w = 2.dp.toPx()
    fun p(x: Float, y: Float) = Offset(x * u, y * u)
    s.parts.forEach { part ->
        when (part) {
            is Part.Wire -> part.points.zipWithNext { a, b -> drawLine(color, p(a.first, a.second), p(b.first, b.second), w) }
            is Part.Dot -> drawCircle(color, 0.12f * u, p(part.x, part.y))
            is Part.Terminal -> drawCircle(color, 0.15f * u, p(part.x, part.y), style = Stroke(w))
            is Part.Comp -> {
                // Súradnice v osi súčiastky: a = pozdĺž (−1…1), b = naprieč.
                fun q(a: Float, b: Float) = if (part.vertical) p(part.x + b, part.y + a) else p(part.x + a, part.y + b)
                when (part.symbol) {
                    Symbol.RESISTOR -> {
                        drawLine(color, q(-1f, 0f), q(-0.7f, 0f), w); drawLine(color, q(0.7f, 0f), q(1f, 0f), w)
                        val tl = q(-0.7f, -0.3f); val br = q(0.7f, 0.3f)
                        drawRect(color, Offset(minOf(tl.x, br.x), minOf(tl.y, br.y)), Size(kotlin.math.abs(br.x - tl.x), kotlin.math.abs(br.y - tl.y)), style = Stroke(w))
                    }
                    Symbol.CAPACITOR -> {
                        drawLine(color, q(-1f, 0f), q(-0.15f, 0f), w); drawLine(color, q(0.15f, 0f), q(1f, 0f), w)
                        drawLine(color, q(-0.15f, -0.5f), q(-0.15f, 0.5f), w * 1.5f); drawLine(color, q(0.15f, -0.5f), q(0.15f, 0.5f), w * 1.5f)
                    }
                    Symbol.INDUCTOR -> {
                        drawLine(color, q(-1f, 0f), q(-0.8f, 0f), w); drawLine(color, q(0.8f, 0f), q(1f, 0f), w)
                        val path = Path()
                        for (i in 0 until 4) {
                            val a0 = -0.8f + i * 0.4f
                            for (k in 0..12) {
                                val t = Math.PI * k / 12
                                val pt = q(a0 + 0.2f - 0.2f * kotlin.math.cos(t).toFloat(), -0.25f * kotlin.math.sin(t).toFloat())
                                if (i == 0 && k == 0) path.moveTo(pt.x, pt.y) else path.lineTo(pt.x, pt.y)
                            }
                        }
                        drawPath(path, color, style = Stroke(w))
                    }
                    Symbol.LED -> {
                        // Dióda: trojuholník v smere prúdu, priečka na katóde, dve šípky von (svetlo).
                        drawLine(color, q(-1f, 0f), q(-0.4f, 0f), w); drawLine(color, q(0.4f, 0f), q(1f, 0f), w)
                        val tri = Path().apply { q(-0.4f, -0.45f).let { moveTo(it.x, it.y) }; q(-0.4f, 0.45f).let { lineTo(it.x, it.y) }; q(0.4f, 0f).let { lineTo(it.x, it.y) }; close() }
                        drawPath(tri, color, style = Stroke(w))
                        drawLine(color, q(0.4f, -0.45f), q(0.4f, 0.45f), w)
                        listOf(-0.15f, 0.2f).forEach { a ->
                            val from = q(a, -0.55f); val to = q(a + 0.3f, -0.95f)
                            drawLine(color, from, to, w * 0.75f)
                            drawLine(color, to, q(a + 0.12f, -0.9f), w * 0.75f); drawLine(color, to, q(a + 0.3f, -0.75f), w * 0.75f)
                        }
                    }
                    Symbol.SOURCE -> {
                        // Zdroj napätia podľa STN EN 60617: kruh s čiarou v smere vodiča, + pri hornej svorke.
                        drawLine(color, q(-1f, 0f), q(1f, 0f), w)
                        drawCircle(color, 0.55f * u, p(part.x, part.y), style = Stroke(w))
                        val plus = q(-0.75f, 0.45f)
                        drawLine(color, Offset(plus.x - 0.12f * u, plus.y), Offset(plus.x + 0.12f * u, plus.y), w)
                        drawLine(color, Offset(plus.x, plus.y - 0.12f * u), Offset(plus.x, plus.y + 0.12f * u), w)
                    }
                }
            }
        }
    }
}

/** Farebný kód (návrh „Bento“): rezistor s hodnotou v karte a pre každý pás riadok farebných kruhov. */
@Composable
fun ColorCodePicker(fields: List<Field>, selected: (Field) -> Int, onSelect: (Field, Int) -> Unit, value: String?) {
    val c = MaterialTheme.colorScheme
    Column(Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(Spacing.m)) {
        Surface(shape = MaterialTheme.shapes.large, color = c.surfaceContainerLowest, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(Spacing.m), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                val bands = fields.map { f -> Color(f.swatches!![selected(f)].first) }
                Canvas(Modifier.fillMaxWidth().height(84.dp)) { drawResistor(bands, c.outline) }
                if (value != null) Text(value, style = MaterialTheme.typography.headlineLarge, color = c.primary, textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth().semantics { liveRegion = LiveRegionMode.Polite })
            }
        }
        fields.forEach { f ->
            Column(verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                Text(f.label, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.semantics { heading() })
                Row(Modifier.horizontalScroll(rememberScrollState()).selectableGroup().padding(vertical = Spacing.xs), horizontalArrangement = Arrangement.spacedBy(Spacing.s)) {
                    f.swatches!!.forEachIndexed { i, (argb, caption) -> Swatch(Color(argb), caption, f.options!![i], i == selected(f)) { onSelect(f, i) } }
                }
            }
        }
    }
}

@Composable
private fun Swatch(color: Color, caption: String, name: String, selected: Boolean, onClick: () -> Unit) {
    val c = MaterialTheme.colorScheme
    val transparent = color.alpha == 0f
    // Text na farbe: čierna alebo biela podľa toho, čo má väčší kontrast (WCAG).
    val l = color.luminance()
    val text = when {
        transparent -> c.onSurface
        (l + 0.05f) / 0.05f >= 1.05f / (l + 0.05f) -> Color.Black
        else -> Color.White
    }
    val ring by androidx.compose.animation.animateColorAsState(if (selected) c.primary else Color.Transparent, label = "vyber")
    Box(
        Modifier.size(56.dp).border(3.dp, ring, CircleShape).padding(5.dp)
            .border(1.dp, c.outlineVariant, CircleShape).background(if (transparent) c.surfaceContainerLowest else color, CircleShape)
            .clip(CircleShape)
            .selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
            .semantics { contentDescription = "$name, $caption" },
        contentAlignment = Alignment.Center,
    ) {
        Text(caption, color = text, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, maxLines = 1,
            autoSize = androidx.compose.foundation.text.TextAutoSize.StepBased(minFontSize = 8.sp, maxFontSize = 13.sp))
    }
}

private fun DrawScope.drawResistor(bands: List<Color>, lead: Color) {
    // Telo rezistora je súčasť ilustrácie (béžový lak ako na ikonách), preto pevná farba.
    val body = Color(0xFFE7C98F); val shine = Color(0xFFF2DDB0)
    val cy = size.height / 2
    val bodyW = size.width * 0.6f
    val left = (size.width - bodyW) / 2
    val bodyH = size.height * 0.78f
    drawLine(lead, Offset(0f, cy), Offset(size.width, cy), 5.dp.toPx(), cap = androidx.compose.ui.graphics.StrokeCap.Round)
    val corner = CornerRadius(bodyH / 2.4f)
    drawRoundRect(body, Offset(left, cy - bodyH / 2), Size(bodyW, bodyH), corner)
    drawRoundRect(shine, Offset(left, cy - bodyH / 2), Size(bodyW, bodyH * 0.32f), CornerRadius(bodyH / 6))
    // Číslice a násobiteľ rovnomerne, posledný pás (tolerancia, TK) oddelený medzerou.
    val bandW = bodyW / 12
    val n = bands.size
    bands.forEachIndexed { i, color ->
        if (color.alpha == 0f) return@forEachIndexed
        val slot = if (i < n - 1 - (if (n == 6) 1 else 0)) i else i + 1
        val x = left + bodyW * 0.14f + slot * bandW * 1.45f
        drawRect(color, Offset(x, cy - bodyH / 2), Size(bandW, bodyH))
        if (color.luminance() > 0.8f) drawRect(lead, Offset(x, cy - bodyH / 2), Size(bandW, bodyH), style = Stroke(1.dp.toPx()))
    }
}
