package sk.voltik.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import sk.voltik.R
import sk.voltik.content.DiagMap
import sk.voltik.content.Kind
import sk.voltik.content.Next
import sk.voltik.ui.theme.Spacing

@Composable
fun MapScreen(map: DiagMap) {
    // História odpovedí: zoznam „indexKroku:áno/nie“; posledná položka môže viesť na verdikt.
    var answers by rememberSaveable(map.id) { mutableStateOf(listOf<Boolean>()) }
    var position: Next = Next.Step(0)
    val visited = mutableListOf<Int>()
    for (a in answers) {
        val s = position as Next.Step
        visited += s.index
        position = if (a) map.steps[s.index].yes else map.steps[s.index].no
    }
    val c = MaterialTheme.colorScheme
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(Spacing.m), verticalArrangement = Arrangement.spacedBy(Spacing.m)) {
        Text(map.subtitle, style = MaterialTheme.typography.bodyLarge)
        InfoCard(R.string.instrument, map.instrument, c.surfaceContainerHigh, c.onSurface)
        InfoCard(R.string.before_start, map.before, c.surfaceContainerHigh, c.onSurface)
        when (val p = position) {
            is Next.Step -> Card(Modifier.semantics { liveRegion = LiveRegionMode.Polite }, colors = CardDefaults.cardColors(containerColor = c.primaryContainer)) {
                Column(Modifier.padding(Spacing.m), verticalArrangement = Arrangement.spacedBy(Spacing.s)) {
                    val step = map.steps[p.index]
                    Text(stringResource(R.string.step_n, p.index + 1), style = MaterialTheme.typography.labelLarge)
                    Text(step.question, style = MaterialTheme.typography.titleLarge)
                    if (step.detail.isNotEmpty()) Text(step.detail, style = MaterialTheme.typography.bodyMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(Spacing.m)) {
                        Button(onClick = { answers = answers + true }, Modifier.weight(1f)) { Text(stringResource(R.string.yes)) }
                        OutlinedButton(onClick = { answers = answers + false }, Modifier.weight(1f)) { Text(stringResource(R.string.no)) }
                    }
                }
            }
            is Next.Verdict -> {
                val (label, container, content) = when (p.kind) {
                    Kind.GOOD -> Triple(R.string.verdict_good, c.tertiaryContainer, c.onTertiaryContainer)
                    Kind.BAD -> Triple(R.string.verdict_bad, c.errorContainer, c.onErrorContainer)
                    Kind.MORE -> Triple(R.string.verdict_more, c.secondaryContainer, c.onSecondaryContainer)
                    Kind.FOUND -> Triple(R.string.verdict_found, c.secondaryContainer, c.onSecondaryContainer)
                }
                Column(Modifier.semantics { liveRegion = LiveRegionMode.Polite }) { InfoCard(label, p.text, container, content) }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.s)) {
            if (answers.isNotEmpty()) {
                TextButton(onClick = { answers = answers.dropLast(1) }) { Text(stringResource(R.string.step_back)) }
                TextButton(onClick = { answers = emptyList() }) { Text(stringResource(R.string.restart)) }
            }
        }
        InfoCard(R.string.map_good, map.good, c.surfaceContainerLow, c.onSurface)
        InfoCard(R.string.map_bad, map.bad, c.surfaceContainerLow, c.onSurface)
        InfoCard(R.string.tip, map.tip, c.surfaceContainerLow, c.onSurface)
        InfoCard(R.string.warning, map.warning, c.errorContainer, c.onErrorContainer)
    }
}
