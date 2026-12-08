package sk.voltik.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import sk.voltik.R
import sk.voltik.content.Block
import sk.voltik.content.Doc
import sk.voltik.ui.theme.Spacing

@Composable
fun DocView(doc: Doc) {
    LazyColumn(Modifier.fillMaxWidth(), contentPadding = androidx.compose.foundation.layout.PaddingValues(Spacing.m),
        verticalArrangement = Arrangement.spacedBy(Spacing.m)) {
        itemsIndexed(doc.blocks) { _, block -> BlockView(block) }
    }
}

@Composable
private fun BlockView(block: Block) {
    when (block) {
        is Block.Heading -> Text(rich(block.text), style = MaterialTheme.typography.titleLarge, modifier = Modifier.semantics { heading() })
        is Block.Para -> Text(rich(block.text), style = MaterialTheme.typography.bodyLarge)
        is Block.Bullets -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            block.items.forEach { Text(rich(if (it.startsWith("    ")) it else "•  $it"), style = MaterialTheme.typography.bodyLarge) }
        }
        is Block.Warning -> Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
            Text(rich(block.text), Modifier.padding(Spacing.m), color = MaterialTheme.colorScheme.onSecondaryContainer)
        }
        is Block.Table -> TableView(block)
    }
}

/** Do 3 stĺpcov klasická mriežka; širšie tabuľky ako karty „hlavička: hodnota“ (čitateľné aj pri 200 % písme). */
@Composable
private fun TableView(t: Block.Table) {
    Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow)) {
        Column(Modifier.padding(Spacing.s)) {
            if (t.header.size <= 3) {
                Row(Modifier.padding(Spacing.s)) {
                    t.header.forEach { Text(rich(it), Modifier.weight(1f), fontWeight = FontWeight.Bold, style = MaterialTheme.typography.labelLarge) }
                }
                t.rows.forEach { row ->
                    HorizontalDivider()
                    Row(Modifier.padding(Spacing.s)) {
                        t.header.indices.forEach { i -> Text(rich(row.getOrElse(i) { "" }), Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium) }
                    }
                }
            } else {
                t.rows.forEachIndexed { r, row ->
                    if (r > 0) HorizontalDivider()
                    Column(Modifier.padding(Spacing.s)) {
                        row.forEachIndexed { i, cell ->
                            val head = t.header.getOrElse(i) { "" }
                            if (cell.isNotBlank()) Text(rich(if (head.isBlank()) cell else "$head: $cell"),
                                style = if (i == 0) MaterialTheme.typography.titleSmall else MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoCard(title: Int, text: String, container: androidx.compose.ui.graphics.Color, content: androidx.compose.ui.graphics.Color) {
    Card(Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = container, contentColor = content)) {
        Column(Modifier.padding(Spacing.m)) {
            Text(stringResource(title), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
            Text(text, style = MaterialTheme.typography.bodyMedium)
        }
    }
}
