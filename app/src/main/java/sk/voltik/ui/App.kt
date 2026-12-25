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
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.Image
import sk.voltik.ui.theme.SpaceGrotesk
import sk.voltik.ui.theme.BrandTeal
import androidx.compose.ui.semantics.heading
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sk.voltik.Catalog
import sk.voltik.Content
import sk.voltik.Item
import sk.voltik.R
import sk.voltik.Store
import sk.voltik.Tab
import sk.voltik.ui.theme.Spacing
import sk.voltik.ui.theme.artTile
import sk.voltik.ui.theme.hero
import sk.voltik.ui.theme.onHero

/** Kam vedie dolná navigácia; DIAG, TABLES a QUIZ sa otvárajú z dlaždíc na domovskej obrazovke. */
private const val HOME = "home"
private const val FAVORITES = "fav"

@Composable
fun VoltikApp(catalog: Catalog, store: Store) {
    var section by rememberSaveable { mutableStateOf(HOME) }
    // Zásobník otvorených položiek (id); prázdny = hlavné obrazovky.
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

    BackHandler(enabled = stack.isNotEmpty() || section != HOME) { if (stack.isNotEmpty()) stack = stack.dropLast(1) else section = HOME }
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
        else Shell(section, { section = it }, catalog, store, open)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun Shell(section: String, onSection: (String) -> Unit, catalog: Catalog, store: Store, open: (String) -> Unit) {
    val c = MaterialTheme.colorScheme
    val nav = listOf(HOME to (R.string.nav_home to Icons.Filled.Home), Tab.CALC.name to (R.string.tab_calc to Icons.Filled.Calculate),
        Tab.LEARN.name to (R.string.tab_learn to Icons.AutoMirrored.Filled.MenuBook), FAVORITES to (R.string.favorites to Icons.Filled.Star))
    val subTab = Tab.entries.firstOrNull { it.name == section }
    Scaffold(
        topBar = {
            if (section != HOME) TopAppBar(
                title = { Text(stringResource(if (section == FAVORITES) R.string.favorites else subTab!!.label), style = MaterialTheme.typography.titleLarge) },
                navigationIcon = { if (nav.none { it.first == section }) IconButton(onClick = { onSection(HOME) }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, stringResource(R.string.back)) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = c.background),
            )
        },
        bottomBar = {
            NavigationBar(containerColor = c.surfaceContainerLowest) {
                nav.forEach { (key, v) ->
                    NavigationBarItem(
                        // Mapy, tabuľky a kvíz sa otvárajú z domovskej obrazovky, preto pri nich svieti Domov.
                        selected = key == section || (key == HOME && nav.none { it.first == section }),
                        onClick = { onSection(key) }, icon = { Icon(v.second, contentDescription = null) },
                        label = { Text(stringResource(v.first), maxLines = 1, autoSize = TextAutoSize.StepBased(minFontSize = 6.sp, maxFontSize = MaterialTheme.typography.labelMedium.fontSize)) },
                    )
                }
            }
        },
    ) { padding ->
        AnimatedContent(section, transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(120)) }, label = "sekcia", modifier = Modifier.padding(padding)) { s ->
            when {
                s == HOME -> HomeScreen(catalog, store, open, onSection)
                s == FAVORITES -> FavoritesScreen(catalog, store, open)
                else -> TabScreen(Tab.valueOf(s), catalog, store, open)
            }
        }
    }
}

@Composable
private fun SearchField(query: String, onQuery: (String) -> Unit) {
    // Pole hľadania nemá viditeľný popisok (len zástupný text), preto ho dostane čítačka obrazovky.
    val searchLabel = stringResource(R.string.search)
    val c = MaterialTheme.colorScheme
    TextField(
        value = query, onValueChange = onQuery, singleLine = true,
        placeholder = { Text(stringResource(R.string.search)) },
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        trailingIcon = { if (query.isNotEmpty()) IconButton(onClick = { onQuery("") }) { Icon(Icons.Filled.Close, contentDescription = stringResource(R.string.search_clear)) } },
        shape = CircleShape,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = c.surfaceContainerLowest, unfocusedContainerColor = c.surfaceContainerLowest,
            focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent,
        ),
        modifier = Modifier.fillMaxWidth().semantics { contentDescription = searchLabel },
    )
}

/** Domov „Bento“: karta Pokračuj, dlaždice kategórií a obľúbené. */
@Composable
private fun HomeScreen(catalog: Catalog, store: Store, open: (String) -> Unit, onSection: (String) -> Unit) {
    var query by rememberSaveable { mutableStateOf("") }
    val c = MaterialTheme.colorScheme
    if (query.isNotBlank()) {
        Column(Modifier.fillMaxSize()) {
            Box(Modifier.padding(Spacing.m)) { SearchField(query) { query = it } }
            ItemList(catalog.items.filter { it.matches(query) }, store, open, showTab = true, title = stringResource(R.string.search_results))
        }
        return
    }
    val count = remember { Tab.entries.associateWith { t -> catalog.items.count { it.tab == t } } }
    val questions = remember { catalog.items.mapNotNull { (it.content as? Content.Test)?.set?.questions?.size }.sum() }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = Spacing.m), verticalArrangement = Arrangement.spacedBy(Spacing.m)) {
        Column(Modifier.padding(top = Spacing.m)) {
            // Značka autora: logo doktorelektro nad názvom aplikácie.
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Spacing.s), modifier = Modifier.padding(bottom = Spacing.xs)) {
                // Logo na tyrkysovom štvorčeku ako ikona aplikácie: čitateľné vo svetlej aj tmavej téme.
                Box(Modifier.size(32.dp).clip(MaterialTheme.shapes.small).background(BrandTeal), contentAlignment = Alignment.Center) {
                    Image(painterResource(R.drawable.brand_mark), contentDescription = null, modifier = Modifier.size(24.dp))
                }
                Text(stringResource(R.string.brand_name), style = MaterialTheme.typography.titleMedium.copy(fontFamily = SpaceGrotesk, fontWeight = FontWeight.Bold), color = c.onSurface)
            }
            Text(stringResource(R.string.app_name), style = MaterialTheme.typography.headlineLarge, modifier = Modifier.semantics { heading() })
            Text(stringResource(R.string.home_subtitle), style = MaterialTheme.typography.bodyMedium, color = c.onSurfaceVariant)
        }
        SearchField(query) { query = it }
        val last = store.recent.value.firstNotNullOfOrNull { catalog[it] }
        ContinueCard(last ?: catalog["ohm"], started = last != null) { (last ?: catalog["ohm"])?.let { open(it.id) } }
        // Dlaždice: vysoká Kalkulačky vľavo, dve menšie vpravo, pod nimi Učivo a Kvíz.
        Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(Spacing.m)) {
            BentoTile(Tab.CALC.label, pluralStringResource(R.plurals.count_calc, count.getValue(Tab.CALC), count.getValue(Tab.CALC)), Art.RESISTOR,
                Modifier.weight(1f).fillMaxHeight(), tall = true) { onSection(Tab.CALC.name) }
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Spacing.m)) {
                BentoTile(Tab.DIAG.label, pluralStringResource(R.plurals.count_diag, count.getValue(Tab.DIAG), count.getValue(Tab.DIAG)), Art.MULTIMETER) { onSection(Tab.DIAG.name) }
                BentoTile(Tab.TABLES.label, pluralStringResource(R.plurals.count_tables, count.getValue(Tab.TABLES), count.getValue(Tab.TABLES)), Art.TABLE) { onSection(Tab.TABLES.name) }
            }
        }
        Row(Modifier.fillMaxWidth().height(IntrinsicSize.Min), horizontalArrangement = Arrangement.spacedBy(Spacing.m)) {
            BentoTile(Tab.LEARN.label, pluralStringResource(R.plurals.count_learn, count.getValue(Tab.LEARN), count.getValue(Tab.LEARN)), Art.BOOK,
                Modifier.weight(1f).fillMaxHeight()) { onSection(Tab.LEARN.name) }
            BentoTile(Tab.QUIZ.label, pluralStringResource(R.plurals.count_quiz, questions, questions), Art.QUIZ,
                Modifier.weight(1f).fillMaxHeight(), accent = true) { onSection(Tab.QUIZ.name) }
        }
        val fav = catalog.items.filter { it.id in store.favorites.value }
        if (fav.isNotEmpty()) {
            Text(stringResource(R.string.favorites), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, modifier = Modifier.semantics { heading() })
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(Spacing.s)) {
                fav.forEach { item ->
                    Surface(onClick = { open(item.id) }, shape = CircleShape, color = c.surfaceContainerLowest) {
                        Row(Modifier.heightIn(min = 48.dp).padding(start = Spacing.s, end = Spacing.m), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Spacing.s)) {
                            ArtIcon(artFor(item.id, item.group), 32.dp)
                            Text(item.title, style = MaterialTheme.typography.labelLarge, maxLines = 1)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(Spacing.m))
    }
}

@Composable
private fun ContinueCard(item: Item?, started: Boolean, onOpen: () -> Unit) {
    if (item == null) return
    val c = MaterialTheme.colorScheme
    val src = remember { MutableInteractionSource() }
    Surface(shape = MaterialTheme.shapes.large, color = c.hero, contentColor = c.onHero, onClick = onOpen, interactionSource = src, modifier = Modifier.fillMaxWidth().pressScale(src)) {
        Row(Modifier.padding(Spacing.m + Spacing.xs), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(Spacing.m)) {
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                Text(stringResource(if (started) R.string.continue_label else R.string.start_label), style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp, color = c.onHero)
                Text(item.title, style = MaterialTheme.typography.headlineSmall)
                Text(item.group, style = MaterialTheme.typography.bodyMedium, color = c.onHero)
                Surface(shape = CircleShape, color = c.onHero, contentColor = c.hero, modifier = Modifier.padding(top = Spacing.s)) {
                    Text(stringResource(R.string.open), Modifier.padding(horizontal = Spacing.m + Spacing.xs, vertical = Spacing.s + Spacing.xs), fontWeight = FontWeight.Bold)
                }
            }
            Box(Modifier.size(88.dp).clip(MaterialTheme.shapes.medium).background(c.artTile), contentAlignment = Alignment.Center) {
                ArtIcon(artFor(item.id, item.group), 72.dp)
            }
        }
    }
}

@Composable
private fun BentoTile(label: Int, count: String, art: Art, modifier: Modifier = Modifier, tall: Boolean = false, accent: Boolean = false, onClick: () -> Unit) {
    val c = MaterialTheme.colorScheme
    val src = remember { MutableInteractionSource() }
    Surface(
        onClick = onClick, shape = MaterialTheme.shapes.large, interactionSource = src,
        color = if (accent) c.secondaryContainer else c.surfaceContainerLowest, contentColor = if (accent) c.onSecondaryContainer else c.onSurface,
        modifier = modifier.fillMaxWidth().pressScale(src),
    ) {
        if (tall) Column(Modifier.padding(Spacing.m), verticalArrangement = Arrangement.SpaceBetween) {
            ArtIcon(art, 88.dp)
            Column(Modifier.padding(top = Spacing.m)) {
                // Pri veľkom písme sa dlhý názov zmenší, aby sa nelámal uprostred slova.
                Text(stringResource(label), style = MaterialTheme.typography.titleLarge, maxLines = 1, autoSize = TextAutoSize.StepBased(minFontSize = 10.sp, maxFontSize = MaterialTheme.typography.titleLarge.fontSize))
                Text(count, style = MaterialTheme.typography.bodyMedium, color = if (accent) c.onSecondaryContainer else c.onSurfaceVariant)
            }
        } else Column(Modifier.padding(Spacing.m), verticalArrangement = Arrangement.spacedBy(Spacing.s)) {
            ArtIcon(art, 40.dp)
            Column {
                Text(stringResource(label), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 1, autoSize = TextAutoSize.StepBased(minFontSize = 10.sp, maxFontSize = MaterialTheme.typography.titleMedium.fontSize))
                Text(count, style = MaterialTheme.typography.bodySmall, color = if (accent) c.onSecondaryContainer else c.onSurfaceVariant)
            }
        }
    }
}

/** Jemné zmenšenie pri stlačení; mierku animácií riadi systém. */
@Composable
fun Modifier.pressScale(source: InteractionSource): Modifier {
    val pressed by source.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.97f else 1f, label = "stlacenie")
    return graphicsLayer { scaleX = scale; scaleY = scale }
}

@Composable
private fun FavoritesScreen(catalog: Catalog, store: Store, open: (String) -> Unit) {
    val fav = catalog.items.filter { it.id in store.favorites.value }
    if (fav.isEmpty()) Text(stringResource(R.string.favorites_empty), Modifier.padding(Spacing.m), color = MaterialTheme.colorScheme.onSurfaceVariant)
    else ItemList(fav, store, open, showTab = true)
}

@Composable
private fun TabScreen(tab: Tab, catalog: Catalog, store: Store, open: (String) -> Unit) {
    var query by rememberSaveable(tab) { mutableStateOf("") }
    val tabItems = remember(tab) { catalog.items.filter { it.tab == tab } }
    Column(Modifier.fillMaxSize()) {
        Box(Modifier.padding(horizontal = Spacing.m, vertical = Spacing.s)) { SearchField(query) { query = it } }
        if (query.isNotBlank()) ItemList(catalog.items.filter { it.matches(query) }, store, open, showTab = true, title = stringResource(R.string.search_results))
        else ItemList(tabItems, store, open, grouped = true)
    }
}

/** Zoznam položiek v bielych skupinových kartách (podľa skupiny alebo jedna skupina s nadpisom). */
@Composable
private fun ItemList(items: List<Item>, store: Store, open: (String) -> Unit, showTab: Boolean = false, grouped: Boolean = false, title: String? = null) {
    val favorites = store.favorites.value
    val emptyText = stringResource(R.string.search_empty)
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = Spacing.l)) {
        fun group(key: String, header: String?, list: List<Item>) {
            if (header != null) item(key = "h-$key") { SectionHeader(header) }
            itemsIndexed(list, key = { _, it -> "$key-${it.id}" }) { i, it ->
                ItemRow(it, it.id in favorites, store, open, showTab, first = i == 0, last = i == list.lastIndex)
            }
        }
        if (items.isEmpty()) item { Text(emptyText, Modifier.padding(Spacing.m)) }
        else if (grouped) items.groupBy { it.group }.forEach { (g, list) -> group("g-$g", g, list) }
        else group("l", title, items)
    }
}

@Composable
private fun SectionHeader(text: String) {
    SectionBand(text, Modifier.padding(start = Spacing.m, end = Spacing.m, top = Spacing.m, bottom = Spacing.s))
}

/** Riadok v skupinovej karte: zaoblené len okraje skupiny, pri stlačení sa jemne zmenší. */
@Composable
private fun ItemRow(item: Item, favorite: Boolean, store: Store, open: (String) -> Unit, showTab: Boolean, first: Boolean, last: Boolean) {
    val r = 24.dp
    val shape = RoundedCornerShape(topStart = if (first) r else 0.dp, topEnd = if (first) r else 0.dp, bottomStart = if (last) r else 0.dp, bottomEnd = if (last) r else 0.dp)
    val source = remember { MutableInteractionSource() }
    val pressed by source.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) 0.97f else 1f, label = "stlacenie")
    Column(Modifier.padding(horizontal = Spacing.m).graphicsLayer { scaleX = scale; scaleY = scale }.clip(shape).background(MaterialTheme.colorScheme.surfaceContainerLowest)) {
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
