package sk.voltik.ui

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import sk.voltik.R
import sk.voltik.ui.theme.Spacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScaffold(title: String, favorite: Boolean, onToggleFavorite: () -> Unit, onBack: () -> Unit, content: @Composable (PaddingValues) -> Unit) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, maxLines = 2) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.back)) }
                },
                actions = { FavoriteButton(favorite, onToggleFavorite) },
            )
        },
        content = content,
    )
}

/** **tučné** → tučné písmo, `kód` → obyčajný text. */
fun rich(text: String): AnnotatedString = buildAnnotatedString {
    text.replace("`", "").split("**").forEachIndexed { i, part ->
        if (i % 2 == 1) withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(part) } else append(part)
    }
}

/** Nadpis sekcie: tučný Space Grotesk, ako v návrhu „Bento“. */
@androidx.compose.runtime.Composable
fun SectionBand(text: String, modifier: androidx.compose.ui.Modifier = androidx.compose.ui.Modifier) {
    Text(
        text, style = androidx.compose.material3.MaterialTheme.typography.titleLarge,
        color = androidx.compose.material3.MaterialTheme.colorScheme.onSurface,
        modifier = modifier.fillMaxWidth().semantics { heading() },
    )
}

/** Vzorec v svetlomodrom rámčeku s neproporcionálnym písmom (ako v ťaháku). */
@androidx.compose.runtime.Composable
fun FormulaBox(formula: String) {
    val c = androidx.compose.material3.MaterialTheme.colorScheme
    Text(
        formula, color = c.onPrimaryContainer,
        style = androidx.compose.material3.MaterialTheme.typography.titleMedium.copy(fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace),
        modifier = androidx.compose.ui.Modifier.fillMaxWidth().background(c.primaryContainer, androidx.compose.material3.MaterialTheme.shapes.extraSmall).padding(Spacing.m),
    )
}
