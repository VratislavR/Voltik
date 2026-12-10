package sk.voltik.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import sk.voltik.Item
import sk.voltik.ui.theme.artTile

/** Farebná ilustrácia položky na svetlom podklade (dekorácia: názov je hneď vedľa). */
@Composable
fun ItemIcon(item: Item) {
    Box(Modifier.size(48.dp).clip(MaterialTheme.shapes.medium).background(MaterialTheme.colorScheme.artTile), contentAlignment = Alignment.Center) {
        ArtIcon(artFor(item.id, item.group), 40.dp)
    }
}
