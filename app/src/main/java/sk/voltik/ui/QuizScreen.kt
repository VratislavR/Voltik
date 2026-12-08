package sk.voltik.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import sk.voltik.R
import sk.voltik.Store
import sk.voltik.content.QuizSet
import sk.voltik.ui.theme.Spacing

@Composable
fun QuizScreen(set: QuizSet, store: Store) {
    var index by rememberSaveable(set.id) { mutableIntStateOf(0) }
    var picked by rememberSaveable(set.id) { mutableStateOf<Int?>(null) }
    var score by rememberSaveable(set.id) { mutableIntStateOf(0) }
    val c = MaterialTheme.colorScheme
    Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(Spacing.m), verticalArrangement = Arrangement.spacedBy(Spacing.m)) {
        if (index >= set.questions.size) {
            Text(stringResource(R.string.quiz_done), style = MaterialTheme.typography.headlineSmall)
            Text(pluralStringResource(R.plurals.quiz_score, score, score, set.questions.size), style = MaterialTheme.typography.titleLarge)
            Text(stringResource(R.string.quiz_best, store.bestScore(set.id).coerceAtLeast(score), set.questions.size))
            Button(onClick = { index = 0; score = 0; picked = null }) { Text(stringResource(R.string.restart)) }
            return@Column
        }
        val q = set.questions[index]
        Text(stringResource(R.string.question_n, index + 1, set.questions.size), style = MaterialTheme.typography.labelLarge)
        Text(q.text, style = MaterialTheme.typography.titleLarge)
        Column(Modifier.selectableGroup()) {
            q.options.forEachIndexed { i, option ->
                Row(
                    Modifier.fillMaxWidth().selectable(selected = picked == i, enabled = picked == null, role = Role.RadioButton) {
                        picked = i
                        if (i == q.correct) score++
                    }.padding(vertical = Spacing.s),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RadioButton(selected = picked == i, onClick = null, enabled = picked == null)
                    Text("${'A' + i}) $option", Modifier.padding(start = Spacing.s), style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
        picked?.let { p ->
            val ok = p == q.correct
            val label = if (ok) stringResource(R.string.correct) else stringResource(R.string.wrong, "${'A' + q.correct}) ${q.options[q.correct]}")
            InfoCard(if (ok) R.string.passes else R.string.fails, if (q.explanation.isEmpty()) label else "$label\n${q.explanation}",
                if (ok) c.tertiaryContainer else c.errorContainer, if (ok) c.onTertiaryContainer else c.onErrorContainer)
            val last = index == set.questions.size - 1
            Button(onClick = {
                if (last) store.saveScore(set.id, score)
                index++; picked = null
            }) { Text(stringResource(if (last) R.string.show_result else R.string.next_question)) }
        }
    }
}
