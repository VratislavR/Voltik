package sk.voltik

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.runtime.mutableStateOf
import androidx.core.content.edit
import sk.voltik.calc.Basics
import sk.voltik.calc.Calculator
import sk.voltik.calc.Codes
import sk.voltik.calc.Electronics
import sk.voltik.calc.Installations
import sk.voltik.content.DiagMap
import sk.voltik.content.Diagnostics
import sk.voltik.content.Doc
import sk.voltik.content.Markdown
import sk.voltik.content.Quiz
import sk.voltik.content.QuizSet
import sk.voltik.content.Tables
import java.text.Normalizer

enum class Tab(@param:StringRes val label: Int) {
    CALC(R.string.tab_calc), DIAG(R.string.tab_diag), TABLES(R.string.tab_tables), LEARN(R.string.tab_learn), QUIZ(R.string.tab_quiz)
}

sealed interface Content {
    data class Calc(val calculator: Calculator) : Content
    data class Page(val doc: Doc) : Content
    data class Map(val map: DiagMap) : Content
    data class Test(val set: QuizSet) : Content
}

data class Item(val id: String, val tab: Tab, val group: String, val title: String, val subtitle: String, val keywords: String, val content: Content) {
    private val searchText = normalize("$title $subtitle $keywords")
    fun matches(query: String) = normalize(query).split(' ').filter { it.isNotBlank() }.all { it in searchText }
}

fun normalize(s: String) = Normalizer.normalize(s.lowercase(), Normalizer.Form.NFD).replace(Regex("\\p{M}"), "")

/** Celý obsah aplikácie. Ťahák sa číta z assets, ostatné je v kóde. */
class Catalog(tahak: String) {
    val items: List<Item> = buildList {
        fun calcs(group: String, tab: Tab, list: List<Calculator>) =
            list.forEach { add(Item(it.id, tab, group, it.title, it.description, it.keywords, Content.Calc(it))) }
        calcs("Základy obvodov", Tab.CALC, Basics.all)
        calcs("Elektronika", Tab.CALC, Electronics.electronics)
        calcs("Prevody a snímače", Tab.CALC, Electronics.conversions)
        calcs("Elektroinštalácie", Tab.CALC, Installations.all)
        fun maps(group: String, list: List<DiagMap>) = list.forEach { add(Item(it.id, Tab.DIAG, group, it.title, it.subtitle, "", Content.Map(it))) }
        maps("Meranie súčiastok multimetrom", Diagnostics.components)
        maps("Poruchy elektroinštalácie", Diagnostics.installation)
        calcs("Kódy a dekódery", Tab.TABLES, Codes.all)
        fun page(id: String, tab: Tab, group: String, title: String, subtitle: String, doc: Doc, keywords: String = "") =
            add(Item(id, tab, group, title, subtitle, keywords, Content.Page(doc)))
        page("rady-e", Tab.TABLES, "Tabuľky", "Rady E6 až E192", "Menovité hodnoty rezistorov a kondenzátorov", Tables.eSeries, "rad e24 e12 rezistor hodnoty")
        page("farby-vodicov", Tab.TABLES, "Tabuľky", "Farby vodičov", "L, N, PE, PEN a staré farby", Tables.wireColors, "farba vodič fáza nulák ochranný")
        page("siete", Tab.TABLES, "Tabuľky", "Sústavy TN-C, TN-S, TN-C-S, TT, IT", "Uzemnenie zdroja a neživých častí", Tables.networkSystems, "sieť sústava pen uzemnenie")
        page("triedy-ochrany", Tab.TABLES, "Tabuľky", "Triedy ochrany spotrebičov", "Trieda 0, I, II, III", Tables.protectionClasses, "trieda ochrany dvojitá izolácia")
        page("kupelna", Tab.TABLES, "Tabuľky", "Kúpeľňa: zóny 0 až 2", "Krytie a povolené zariadenia", Tables.bathroom, "kúpeľňa zóna sprcha vaňa ip")
        page("vypinace", Tab.TABLES, "Tabuľky", "Radenie vypínačov 1, 5, 6, 7", "Jednopólový, sériový, striedavý, krížový", Tables.switches, "vypínač prepínač schodiskový krížový")
        page("zasuvka", Tab.TABLES, "Tabuľky", "Zásuvka na Slovensku", "Zapojenie L, N, PE a kontrola", Tables.socket, "zásuvka zapojenie fáza vľavo")
        Markdown.chapters(tahak).forEachIndexed { i, (title, doc) ->
            page("tahak-$i", Tab.LEARN, "Ťahák", title.substringAfter(". "), "Kapitola ${i + 1}", doc, "ťahák vzorce")
        }
        page("bezpecnost", Tab.LEARN, "Bezpečnosť", "Bezpečnosť a prvá pomoc", "5 pravidiel, účinky prúdu, 155 a 112, kvalifikácie", Tables.safety,
            "bezpečnosť prvá pomoc úraz 508/2009 kvalifikácia")
        Quiz.all.forEach { add(Item(it.id, Tab.QUIZ, "Testy", it.title, "${it.subtitle} · ${it.questions.size} otázok", "", Content.Test(it))) }
    }
    private val byId = items.associateBy { it.id }
    operator fun get(id: String) = byId[id]
}

/** Obľúbené, naposledy použité a najlepšie výsledky kvízu: len v telefóne (SharedPreferences). */
class Store(context: Context) {
    private val prefs = context.getSharedPreferences("voltik", Context.MODE_PRIVATE)
    val favorites = mutableStateOf(prefs.getStringSet("favorites", emptySet())!!.toSet())
    val recent = mutableStateOf(prefs.getString("recent", "")!!.split(',').filter { it.isNotEmpty() })
    val disclaimerAccepted = mutableStateOf(prefs.getBoolean("disclaimer", false))

    fun toggleFavorite(id: String) {
        favorites.value = if (id in favorites.value) favorites.value - id else favorites.value + id
        prefs.edit { putStringSet("favorites", favorites.value) }
    }

    fun opened(id: String) {
        recent.value = (listOf(id) + recent.value.filter { it != id }).take(RECENT_LIMIT)
        prefs.edit { putString("recent", recent.value.joinToString(",")) }
    }

    fun acceptDisclaimer() {
        disclaimerAccepted.value = true
        prefs.edit { putBoolean("disclaimer", true) }
    }

    fun bestScore(quizId: String) = prefs.getInt("best-$quizId", -1)
    fun saveScore(quizId: String, score: Int) {
        if (score > bestScore(quizId)) prefs.edit { putInt("best-$quizId", score) }
    }

    private companion object { const val RECENT_LIMIT = 10 }
}
