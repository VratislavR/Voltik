package sk.voltik.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import sk.voltik.Catalog
import sk.voltik.Content
import sk.voltik.Item
import sk.voltik.R
import sk.voltik.Store
import sk.voltik.Tab
import sk.voltik.ui.theme.Spacing

@Composable
fun VoltikApp(catalog: Catalog, store: Store) {
    var tab by rememberSaveable { mutableStateOf(Tab.CALC) }
    // Zásobník otvorených položiek (id); prázdny = zoznam záložiek.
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

    BackHandler(enabled = stack.isNotEmpty()) { stack = stack.dropLast(1) }
    // Detail sa vysunie sprava, pri návrate sa zasunie späť (rešpektuje systémové škálovanie animácií).
    AnimatedContent(
        targetState = stack.lastOrNull(),
        transitionSpec = {
            val forward = targetState != null && initialState == null
            (slideInHorizontally { if (forward) it / 3 else -it / 3 } + fadeIn(tween(220))) togetherWith
                (slideOutHorizontally { if (forward) -it / 3 else it / 3 } + fadeOut(tween(160)))
        },
        label = "navigacia",
    ) { id ->
        val current = id?.let { catalog[it] }
        if (current != null) DetailScreen(current, store, onBack = { stack = stack.dropLast(1) })
        else Home(tab, { tab = it }, catalog, store, open)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Home(tab: Tab, onTab: (Tab) -> Unit, catalog: Catalog, store: Store, open: (String) -> Unit) {
    val c = MaterialTheme.colorScheme
    val pager = rememberPagerState(initialPage = tab.ordinal) { Tab.entries.size }
    val scope = rememberCoroutineScope()
    // Potiahnutie prstom medzi záložkami aj ťuknutie na záložku vedú k tomu istému stavu.
    LaunchedEffect(pager.currentPage) { onTab(Tab.entries[pager.currentPage]) }
    Scaffold(topBar = {
        Column {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name), fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = c.primary, titleContentColor = c.onPrimary),
            )
            PrimaryScrollableTabRow(
                selectedTabIndex = pager.currentPage, containerColor = c.primary, contentColor = c.onPrimary, edgePadding = Spacing.s,
                indicator = { TabRowDefaults.PrimaryIndicator(Modifier.tabIndicatorOffset(pager.currentPage, matchContentSize = true), width = Dp.Unspecified, color = c.secondaryContainer) },
                divider = {},
            ) {
                Tab.entries.forEach { t ->
                    Tab(selected = t.ordinal == pager.currentPage, onClick = { scope.launch { pager.animateScrollToPage(t.ordinal) } },
                        selectedContentColor = c.onPrimary, unselectedContentColor = c.onPrimary.copy(alpha = 0.8f),
                        text = { Text(stringResource(t.label).uppercase(), fontWeight = FontWeight.Bold, letterSpacing = 1.sp, maxLines = 1) })
                }
            }
        }
    }) { padding ->
        HorizontalPager(pager, Modifier.fillMaxSize(), beyondViewportPageCount = 0, key = { it }) { page ->
            TabScreen(Tab.entries[page], catalog, store, open, padding)
        }
    }
}

@Composable
private fun TabScreen(tab: Tab, catalog: Catalog, store: Store, open: (String) -> Unit, padding: PaddingValues) {
    var query by rememberSaveable(tab) { mutableStateOf("") }
    val favorites = store.favorites.value
    val tabItems = remember(tab) { catalog.items.filter { it.tab == tab } }
    val c = MaterialTheme.colorScheme
    // Pole hľadania nemá viditeľný popisok (len zástupný text), preto ho dostane čítačka obrazovky.
    val searchLabel = stringResource(R.string.search)
    val resultsTitle = stringResource(R.string.search_results); val emptyText = stringResource(R.string.search_empty)
    val favTitle = stringResource(R.string.favorites); val recentTitle = stringResource(R.string.recent)
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(top = padding.calculateTopPadding(), bottom = Spacing.l)) {
        item {
            TextField(
                value = query, onValueChange = { query = it }, singleLine = true,
                placeholder = { Text(stringResource(R.string.search)) },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) IconButton(onClick = { query = "" }) {
                        Icon(Icons.Filled.Close, contentDescription = stringResource(R.string.search_clear))
                    }
                },
                shape = CircleShape,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = c.surfaceContainerHigh, unfocusedContainerColor = c.surfaceContainerHigh,
                    focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent,
                ),
                modifier = Modifier.fillMaxWidth().padding(horizontal = Spacing.m, vertical = Spacing.m).semantics { contentDescription = searchLabel },
            )
        }
        fun group(key: String, title: String, list: List<Item>, showTab: Boolean = false) {
            item(key = "h-$key") { SectionHeader(title) }
            itemsIndexed(list, key = { _, it -> "$key-${it.id}" }) { i, it ->
                ItemRow(it, it.id in favorites, store, open, showTab, first = i == 0, last = i == list.lastIndex)
            }
        }
        if (query.isNotBlank()) {
            // Hľadanie prechádza celý obsah, nielen aktuálnu záložku.
            val results = catalog.items.filter { it.matches(query) }
            if (results.isEmpty()) {
                item { SectionHeader(resultsTitle) }
                item { Text(emptyText, Modifier.padding(Spacing.m)) }
            } else group("s", resultsTitle, results, showTab = true)
        } else {
            val fav = tabItems.filter { it.id in favorites }
            if (fav.isNotEmpty()) group("f", favTitle, fav)
            val recent = store.recent.value.mapNotNull { catalog[it] }.filter { it.tab == tab && it.id !in favorites }.take(3)
            if (recent.isNotEmpty()) group("r", recentTitle, recent)
            tabItems.groupBy { it.group }.forEach { (g, list) -> group("g-$g", g, list) }
        }
    }
}

@Composable
private fun SectionHeader(text: String) {
    SectionBand(text, Modifier.padding(start = Spacing.m, end = Spacing.m, top = Spacing.m, bottom = Spacing.s))
}

/** Riadok v skupinovej karte: zaoblené len okraje skupiny, pri stlačení sa jemne zmenší. */
@Composable
private fun ItemRow(item: Item, favorite: Boolean, store: Store, open: (String) -> Unit, showTab: Boolean, first: Boolean, last: Boolean) {
    val r = 16.dp
    val shape = RoundedCornerShape(topStart = if (first) r else 0.dp, topEnd = if (first) r else 0.dp, bottomStart = if (last) r else 0.dp, bottomEnd = if (last) r else 0.dp)
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.97f else 1f, label = "stlacenie")
    Column(Modifier.padding(horizontal = Spacing.m).graphicsLayer { scaleX = scale; scaleY = scale }.clip(shape).background(MaterialTheme.colorScheme.surfaceContainerLow)) {
        ListItem(
            leadingContent = { ItemIcon(item) },
            headlineContent = { Text(item.title, style = MaterialTheme.typography.titleMedium) },
            supportingContent = if (showTab) { { Text(stringResource(item.tab.label)) } } else null,
            trailingContent = { FavoriteButton(favorite) { store.toggleFavorite(item.id) } },
            colors = ListItemDefaults.colors(containerColor = Color.Transparent),
            modifier = Modifier.clickable(interactionSource = source, indication = ripple()) { open(item.id) },
        )
        if (!last) HorizontalDivider(Modifier.padding(start = 80.dp), color = MaterialTheme.colorScheme.outlineVariant)
    }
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
