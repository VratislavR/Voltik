package sk.voltik.ui

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.ElectricalServices
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.TableChart
import androidx.compose.material.icons.filled.Troubleshoot
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import sk.voltik.Catalog
import sk.voltik.Content
import sk.voltik.Item
import sk.voltik.R
import sk.voltik.Store
import sk.voltik.Tab
import sk.voltik.ui.theme.Spacing

private val Tab.icon: ImageVector
    get() = when (this) {
        Tab.CALC -> Icons.Filled.Calculate
        Tab.DIAG -> Icons.Filled.Troubleshoot
        Tab.TABLES -> Icons.Filled.TableChart
        Tab.LEARN -> Icons.AutoMirrored.Filled.MenuBook
        Tab.QUIZ -> Icons.Filled.Quiz
    }

@Composable
fun VoltikApp(catalog: Catalog, store: Store) {
    var tab by rememberSaveable { mutableStateOf(Tab.CALC) }
    // Zásobník otvorených položiek (id); prázdny = zoznam aktuálnej záložky.
    var stack by rememberSaveable { mutableStateOf(listOf<String>()) }
    val open: (String) -> Unit = { id -> store.opened(id); stack = stack + id }

    if (!store.disclaimerAccepted.value) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text(stringResource(R.string.disclaimer_title)) },
            text = { Text(stringResource(R.string.disclaimer_text)) },
            confirmButton = { TextButton(onClick = store::acceptDisclaimer) { Text(stringResource(R.string.disclaimer_ok)) } },
        )
    }

    val current = stack.lastOrNull()?.let { catalog[it] }
    if (current != null) {
        BackHandler { stack = stack.dropLast(1) }
        DetailScreen(current, store, onBack = { stack = stack.dropLast(1) })
        return
    }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            Tab.entries.forEach { t ->
                item(
                    selected = t == tab,
                    onClick = { tab = t },
                    icon = { Icon(t.icon, contentDescription = null) },
                    label = {
                        // Pri veľkom písme sa popisok zmenší namiesto zalomenia do viacerých riadkov.
                        Text(stringResource(t.label), maxLines = 1, autoSize = TextAutoSize.StepBased(minFontSize = 5.sp, maxFontSize = MaterialTheme.typography.labelMedium.fontSize))
                    },
                )
            }
        },
    ) {
        TabScreen(tab, catalog, store, open)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TabScreen(tab: Tab, catalog: Catalog, store: Store, open: (String) -> Unit) {
    var query by rememberSaveable(tab) { mutableStateOf("") }
    val favorites = store.favorites.value
    val tabItems = remember(tab) { catalog.items.filter { it.tab == tab } }
    Scaffold(topBar = { TopAppBar(title = { Text(stringResource(tab.label)) }) }) { padding ->
        LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(top = padding.calculateTopPadding(), bottom = Spacing.l)) {
            item {
                OutlinedTextField(
                    value = query, onValueChange = { query = it }, singleLine = true,
                    label = { Text(stringResource(R.string.search)) },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    trailingIcon = {
                        if (query.isNotEmpty()) IconButton(onClick = { query = "" }) {
                            Icon(Icons.Filled.Close, contentDescription = stringResource(R.string.search_clear))
                        }
                    },
                    modifier = Modifier.fillMaxWidth().padding(horizontal = Spacing.m, vertical = Spacing.s),
                )
            }
            if (query.isNotBlank()) {
                // Hľadanie prechádza celý obsah, nielen aktuálnu záložku.
                val results = catalog.items.filter { it.matches(query) }
                item { SectionHeader(stringResource(R.string.search_results)) }
                if (results.isEmpty()) item { Text(stringResource(R.string.search_empty), Modifier.padding(Spacing.m)) }
                items(results, key = { "s-" + it.id }) { ItemRow(it, it.id in favorites, store, open, showTab = true) }
            } else {
                val fav = tabItems.filter { it.id in favorites }
                if (fav.isNotEmpty()) {
                    item { SectionHeader(stringResource(R.string.favorites)) }
                    items(fav, key = { "f-" + it.id }) { ItemRow(it, true, store, open) }
                }
                val recent = store.recent.value.mapNotNull { catalog[it] }.filter { it.tab == tab && it.id !in favorites }.take(3)
                if (recent.isNotEmpty()) {
                    item { SectionHeader(stringResource(R.string.recent)) }
                    items(recent, key = { "r-" + it.id }) { ItemRow(it, false, store, open) }
                }
                tabItems.groupBy { it.group }.forEach { (group, list) ->
                    item(key = "g-$group") { SectionHeader(group) }
                    items(list, key = { it.id }) { ItemRow(it, it.id in favorites, store, open) }
                }
            }
        }
    }
}

@Composable
private fun SectionHeader(text: String) {
    Text(
        text, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(start = Spacing.m, end = Spacing.m, top = Spacing.m, bottom = Spacing.xs).semantics { heading() },
    )
}

private fun groupIcon(group: String): ImageVector = when (group) {
    "Základy obvodov" -> Icons.Filled.ElectricBolt
    "Elektroinštalácie" -> Icons.Filled.ElectricalServices
    "Meranie súčiastok multimetrom" -> Icons.Filled.Memory
    "Poruchy elektroinštalácie" -> Icons.Filled.Build
    "Kódy a dekódery" -> Icons.Filled.Palette
    "Ťahák" -> Icons.AutoMirrored.Filled.MenuBook
    "Bezpečnosť" -> Icons.Filled.HealthAndSafety
    "Testy" -> Icons.Filled.Quiz
    else -> Icons.Filled.TableChart
}

@Composable
private fun ItemRow(item: Item, favorite: Boolean, store: Store, open: (String) -> Unit, showTab: Boolean = false) {
    ListItem(
        leadingContent = {
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.size(40.dp)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(groupIcon(item.group), contentDescription = null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }
        },
        headlineContent = { Text(item.title) },
        supportingContent = { Text(if (showTab) "${stringResource(item.tab.label)} · ${item.subtitle}" else item.subtitle) },
        trailingContent = { FavoriteButton(favorite) { store.toggleFavorite(item.id) } },
        modifier = Modifier.clickable { open(item.id) },
    )
}

@Composable
fun FavoriteButton(favorite: Boolean, onToggle: () -> Unit) {
    IconButton(onClick = onToggle) {
        Icon(
            if (favorite) Icons.Filled.Star else Icons.Filled.StarBorder,
            contentDescription = stringResource(if (favorite) R.string.favorite_remove else R.string.favorite_add),
            tint = if (favorite) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun DetailScreen(item: Item, store: Store, onBack: () -> Unit) {
    DetailScaffold(item.title, item.id in store.favorites.value, { store.toggleFavorite(item.id) }, onBack) { padding ->
        Box(Modifier.padding(padding)) {
            when (val c = item.content) {
                is Content.Calc -> CalculatorScreen(c.calculator)
                is Content.Page -> DocView(c.doc)
                is Content.Map -> MapScreen(c.map)
                is Content.Test -> QuizScreen(c.set, store)
            }
        }
    }
}
