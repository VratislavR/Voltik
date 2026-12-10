package sk.voltik.ui

import android.content.Intent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.unit.dp
import androidx.compose.animation.togetherWith
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import sk.voltik.R
import sk.voltik.calc.CalcException
import sk.voltik.calc.Calculator
import sk.voltik.calc.Field
import sk.voltik.calc.Result
import sk.voltik.calc.Values
import sk.voltik.core.Num
import sk.voltik.ui.theme.Spacing

private sealed interface Outcome {
    data object Empty : Outcome
    data class Error(val message: String) : Outcome
    data class Ok(val result: Result) : Outcome
}

private fun initial(f: Field) = if (f.options != null) f.default.ifEmpty { "0" } else f.default

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CalculatorScreen(calc: Calculator) {
    var modeIndex by rememberSaveable(calc.id) { mutableIntStateOf(0) }
    // Kľúč „režim/pole“, aby si každý režim pamätal svoje hodnoty aj po otočení displeja.
    var values by rememberSaveable(calc.id) { mutableStateOf<Map<String, String>>(hashMapOf()) }
    val mode = calc.modes[modeIndex]
    var editing by remember(calc.id, modeIndex) { mutableStateOf<Field?>(null) }
    fun valueOf(f: Field) = values["$modeIndex/${f.id}"] ?: initial(f)

    val invalid = mode.fields.filter { f -> f.options == null && !f.text && valueOf(f).isNotBlank() && Num.parse(valueOf(f), f.unit) == null }.map { it.id }.toSet()
    val outcome = remember(values, modeIndex) {
        val missing = mode.fields.any { !it.optional && valueOf(it).isBlank() }
        if (missing || invalid.isNotEmpty()) Outcome.Empty
        else try {
            val numbers = mode.fields.filter { !it.text }.associate { f ->
                f.id to (if (f.options != null) valueOf(f).toDouble() else Num.parse(valueOf(f), f.unit))
            }
            Outcome.Ok(mode.solve(Values(numbers, mode.fields.filter { it.text }.associate { it.id to valueOf(it) })))
        } catch (e: CalcException) {
            Outcome.Error(e.message.orEmpty())
        } catch (e: IllegalArgumentException) {
            Outcome.Error("Pre tieto hodnoty sa výsledok nedá vypočítať.")
        }
    }

    Column(
        Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).imePadding().padding(Spacing.m),
        verticalArrangement = Arrangement.spacedBy(Spacing.m),
    ) {
        Text(calc.description, style = MaterialTheme.typography.bodyLarge)
        SectionBand(stringResource(R.string.formula))
        FormulaBox(calc.formula)
        if (calc.modes.size > 1) {
            SectionBand(stringResource(R.string.mode))
            FlowRow(Modifier.selectableGroup(), horizontalArrangement = Arrangement.spacedBy(Spacing.s)) {
                calc.modes.forEachIndexed { i, m ->
                    FilterChip(selected = i == modeIndex, onClick = { modeIndex = i }, label = { Text(m.label) })
                }
            }
        }
        fun set(f: Field, v: String) { values = values + ("$modeIndex/${f.id}" to v) }
        // Pri veľkom písme sa schéma a farebné stĺpce nezmestia, vtedy ostanú klasické polia.
        val big = LocalDensity.current.fontScale > 1.3f
        val schematic = mode.schematic.takeIf { !big }
        val swatchFields = mode.fields.takeIf { !big && it.isNotEmpty() && it.all { f -> f.swatches != null } }
        val tileIds = schematic?.tiles?.map { it.id }.orEmpty().toSet()
        if (schematic != null) {
            val outputs = (outcome as? Outcome.Ok)?.result?.outputs.orEmpty()
            SchematicPanel(schematic, state = { t ->
                val f = mode.fields.find { it.id == t.id }
                val o = outputs.find { it.key == t.id }
                when {
                    f != null && valueOf(f).isNotBlank() -> TileState(t.label, Num.parse(valueOf(f), f.unit)?.let { Num.eng(it, f.unit) } ?: valueOf(f), TileKind.INPUT, f)
                    o != null -> TileState(t.label, o.value, TileKind.COMPUTED, f)
                    else -> TileState(t.label, "?", TileKind.EMPTY, f)
                }
            }, onEdit = { editing = it })
            Text(stringResource(R.string.schematic_hint), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (swatchFields != null) ColorCodePicker(swatchFields, selected = { valueOf(it).toIntOrNull() ?: 0 }, onSelect = { f, i -> set(f, i.toString()) },
            value = (outcome as? Outcome.Ok)?.result?.outputs?.filter { it.main }?.joinToString(" · ") { it.value })
        editing?.let { f -> EditValueDialog(f, valueOf(f), onDone = { set(f, it); editing = null }, onDismiss = { editing = null }) }
        mode.fields.filter { it.id !in tileIds && swatchFields == null }.forEach { f ->
            val set: (String) -> Unit = { v -> set(f, v) }
            if (f.options != null) ChoiceField(f, valueOf(f).toIntOrNull() ?: 0) { set(it.toString()) }
            else OutlinedTextField(
                value = valueOf(f), onValueChange = set, singleLine = true,
                label = { Text(if (f.optional) "${f.label} (${stringResource(R.string.optional)})" else f.label) },
                suffix = { if (f.unit.isNotEmpty()) Text(f.unit) },
                isError = f.id in invalid,
                supportingText = when {
                    f.id in invalid -> { { Text(stringResource(R.string.invalid_number)) } }
                    f.hint.isNotEmpty() -> { { Text(f.hint) } }
                    else -> null
                },
                keyboardOptions = KeyboardOptions(
                    capitalization = if (f.text) KeyboardCapitalization.Characters else KeyboardCapitalization.None,
                    autoCorrectEnabled = false, imeAction = ImeAction.Next,
                ),
                modifier = Modifier.fillMaxWidth(),
            )
        }
        if (schematic == null && mode.fields.any { it.options == null && !it.text }) {
            Text(stringResource(R.string.input_hint), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        ResultCard(calc, outcome, mode.fields.filter { valueOf(it).isNotBlank() }.map { f ->
            f.label to (f.options?.getOrNull(valueOf(f).toInt()) ?: if (f.unit.isEmpty()) valueOf(f) else "${valueOf(f)} ${f.unit}")
        })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ChoiceField(f: Field, selected: Int, onSelect: (Int) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val options = f.options!!
    ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
        OutlinedTextField(
            value = options.getOrElse(selected) { options.first() }, onValueChange = {}, readOnly = true, label = { Text(f.label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
            modifier = Modifier.fillMaxWidth().menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
        )
        ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
            options.forEachIndexed { i, o -> DropdownMenuItem(text = { Text(o) }, onClick = { onSelect(i); expanded = false }) }
        }
    }
}

@Composable
private fun ResultCard(calc: Calculator, outcome: Outcome, inputs: List<Pair<String, String>>) {
    val liveRegion = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
    when (outcome) {
        Outcome.Empty -> Text(stringResource(R.string.fill_values), color = MaterialTheme.colorScheme.onSurfaceVariant)
        is Outcome.Error -> Card(liveRegion.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
            Text(outcome.message, Modifier.padding(Spacing.m), color = MaterialTheme.colorScheme.onErrorContainer)
        }
        is Outcome.Ok -> {
            val r = outcome.result
            var showSteps by rememberSaveable { mutableStateOf(false) }
            SectionBand(stringResource(R.string.results))
            OutlinedCard(liveRegion.fillMaxWidth(), shape = MaterialTheme.shapes.extraSmall, border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)) {
                Column(Modifier.padding(Spacing.m), verticalArrangement = Arrangement.spacedBy(Spacing.s)) {
                    r.ok?.let { ok -> Verdict(ok) }
                    r.outputs.forEach { o ->
                        Column {
                            Text(o.label, style = MaterialTheme.typography.labelLarge)
                            // Nová hodnota sa vymení krátkym prelínaním, aby bolo vidno, že sa výsledok zmenil.
                            androidx.compose.animation.AnimatedContent(o.value, transitionSpec = {
                                (androidx.compose.animation.fadeIn() + androidx.compose.animation.slideInVertically { it / 3 }) togetherWith androidx.compose.animation.fadeOut()
                            }, label = "vysledok") { value ->
                                Text(value, style = if (o.main) MaterialTheme.typography.headlineSmall else MaterialTheme.typography.bodyLarge,
                                    fontWeight = if (o.main) FontWeight.SemiBold else FontWeight.Normal, color = if (o.main) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface)
                            }
                        }
                    }
                }
            }
            if (r.steps.isNotEmpty()) {
                TextButton(onClick = { showSteps = !showSteps }) { Text(stringResource(if (showSteps) R.string.steps_hide else R.string.steps_show)) }
                androidx.compose.animation.AnimatedVisibility(showSteps) { Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(Spacing.m), verticalArrangement = Arrangement.spacedBy(Spacing.s)) { r.steps.forEach { Text(it) } } } }
            }
            r.notes.forEach { Text("ℹ $it", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant) }
            val context = LocalContext.current
            val chooserTitle = stringResource(R.string.share_chooser)
            OutlinedButton(onClick = {
                val text = buildString {
                    appendLine("${calc.title} (Voltík)")
                    inputs.forEach { (k, v) -> appendLine("$k: $v") }
                    appendLine("—")
                    r.outputs.forEach { appendLine("${it.label}: ${it.value}") }
                    r.steps.forEach { appendLine(it) }
                }
                val send = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)
                context.startActivity(Intent.createChooser(send, chooserTitle))
            }) {
                Icon(Icons.Filled.Share, contentDescription = null)
                Text(stringResource(R.string.share), Modifier.padding(start = Spacing.s))
            }
        }
    }
}

@Composable
fun Verdict(ok: Boolean) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(if (ok) Icons.Filled.CheckCircle else Icons.Filled.Cancel, contentDescription = null,
            tint = if (ok) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error)
        Text(stringResource(if (ok) R.string.passes else R.string.fails), Modifier.padding(start = Spacing.s),
            style = MaterialTheme.typography.titleMedium, color = if (ok) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error)
    }
}
