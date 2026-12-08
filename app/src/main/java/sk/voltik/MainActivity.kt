package sk.voltik

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import sk.voltik.ui.VoltikApp
import sk.voltik.ui.theme.VoltikTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val catalog = Catalog(assets.open("tahak.md").bufferedReader().use { it.readText() })
        val store = Store(this)
        setContent { VoltikTheme { VoltikApp(catalog, store) } }
    }
}
