package com.example.wordcloud2

import android.os.Bundle
import android.widget.FrameLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.wordcloud2.ui.theme.WordCloud2Theme
import java.util.Collections
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            var list by rememberSaveable {
                mutableStateOf(listOf(
                    ActiveWord("St.Joseph", 0xffff0000.toInt()),
                    ActiveWord("St.Christophorus", 0xffff8000.toInt()),
                    ActiveWord("St.Hedwig", 0xffffff00.toInt()),
                    ActiveWord("Hl.Ewalde", 0xff00ff00.toInt()),
                    ActiveWord("Vielfalt", 0xff00ffff.toInt()),
                    ActiveWord("Glaube", 0xff0000ff.toInt()),
                    ActiveWord("Freude", 0xffff00ff.toInt()),
                ))
            }
            var allWordsList by rememberSaveable {
                mutableStateOf(listOf(
                    "Abenteuer", "Abwechslung", "Achtsamkeit", "Ästhetik", "Akzeptanz",
                    "Anerkennung", "Anstand", "Ausgeglichenheit", "Austausch", "Authentizität",
                    "Begeisterung", "Beliebtheit", "Berühmtheit", "Bescheidenheit", "Beziehungen",
                    "Bildung", "Dankbarkeit", "Demokratie", "Demut", "Direktheit",
                    "Diskretion", "Disziplin", "Diversität", "Ehre", "Ehrlichkeit",
                    "Eigenständigkeit", "Einen Unterschied machen", "Einfachheit", "Einfallsreichtum", "Einfluss",
                    "Einzigartigkeit", "Empathie", "Energie", "Entspannung", "Erfahrung",
                    "Erfolg", "Fairness", "Familie", "Fantasie", "Fleiß",
                    "Flexibilität", "Freiheit", "Freude", "Freundlichkeit", "Freundschaft",
                    "Frieden", "Fülle", "Gelassenheit", "Genuss", "Genügsamkeit",
                    "Gerechtigkeit", "Geselligkeit", "Gesundheit", "Glaube", "Glaubwürdigkeit",
                    "Großzügigkeit", "Güte", "Harmonie", "Heilung", "Heiterkeit",
                    "Herzlichkeit", "Hilfsbereitschaft", "Humor", "Klarheit", "Konformität", "Kontrolle",
                    "Kreativität", "Lebendigkeit", "Leichtigkeit", "Leidenschaft", "Lernen",
                    "Liebe", "Loyalität", "Minimalismus", "Mitgefühl", "Mut",
                    "Nachhaltigkeit", "Neugierde", "Nächstenliebe", "Offenheit", "Optimismus",
                    "Ordnung", "Persönliches Wachstum", "Pünktlichkeit", "Religion", "Respekt",
                    "Risikobereitschaft", "Romantik", "Ruhe", "Ruhm", "Schönheit",
                    "Selbsterkenntnis", "Selbstliebe", "Selbstvertrauen", "Sicherheit",
                    "Sinn", "Sorgfalt",
                    "Spaß", "Spiritualität", "Sportlichkeit", "Stille", "Teamgeist",
                    "Teilen", "Toleranz", "Unabhängigkeit", "Verantwortung", "Vertrauen",
                    "Vielfalt", "Wahrheit", "Weisheit", "Weiterentwicklung", "Wertschätzung", "Wissen",
                    "Wohlstand", "Zuverlässigkeit", "Zuversicht"
                ))
            }
            var showDialog by remember { mutableStateOf(false) }

            val onDelete: (ActiveWord) -> Unit = { list = list - it }
            val onMoveUp: (ActiveWord) -> Unit = { word ->
                val index = list.indexOf(word)
                if (index > 0) {
                    val mutableList = list.toMutableList()
                    Collections.swap(mutableList, index, index - 1)
                    list = mutableList
                }
            }
            val onMoveDown: (ActiveWord) -> Unit = { word ->
                val index = list.indexOf(word)
                if (index != -1 && index < list.size - 1) {
                    val mutableList = list.toMutableList()
                    Collections.swap(mutableList, index, index + 1)
                    list = mutableList
                }
            }
            val onChangeColor: (ActiveWord) -> Unit = { word ->
                val index = list.indexOf(word)
                if (index != -1) {
                    val r = Random.nextInt(0, 255)
                    val g = Random.nextInt(0, 255)
                    val b = Random.nextInt(0, 255)
                    val randomColor = (0xFF shl 24) or (r shl 16) or (g shl 8) or b
                    val newList = list.toMutableList()
                    newList[index] = word.copy(color = randomColor)
                    list = newList
                }
            }
            val onAddWord: (String) -> Unit = { word ->
                val r = Random.nextInt(0, 255)
                val g = Random.nextInt(0, 255)
                val b = Random.nextInt(0, 255)
                val randomColor = (0xFF shl 24) or (r shl 16) or (g shl 8) or b
                list = list + ActiveWord(word, randomColor)
            }
            val onEdit = { showDialog = true }
            val onDialogDismiss = { showDialog = false }
            val onDialogConfirm = { word: String ->
                allWordsList = (allWordsList + word).sorted()
                showDialog = false
            }

            WordCloud2Theme {
                if (showDialog) {
                    AddWordDialog(onDismiss = onDialogDismiss, onConfirm = onDialogConfirm)
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.White
                ) { innerPadding ->
                    AndroidView(
                        modifier = Modifier.padding(innerPadding),
                        factory = { context ->
                            val root = FrameLayout(context)
                            val view = android.view.LayoutInflater.from(context)
                                .inflate(R.layout.main_panel, root, false)
                            view.findViewById<ComposeView>(R.id.compose_view).setContent {
                                BoxWithConstraints {
                                    if (this.maxWidth > 800.dp) {
                                        Row {
                                            Cloud(entries = list, modifier = Modifier.weight(2f))
                                            Column(modifier = Modifier.weight(1f)) {
                                                ActiveWordsApp(
                                                    words = list,
                                                    onDelete = onDelete,
                                                    onMoveUp = onMoveUp,
                                                    onMoveDown = onMoveDown,
                                                    onChangeColor = onChangeColor,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                WordListApp(
                                                    words = allWordsList,
                                                    onAddWord = onAddWord,
                                                    onEdit = onEdit,
                                                    modifier = Modifier.weight(1f)
                                                )
                                            }
                                        }
                                    } else {
                                        Column {
                                            Cloud(entries = list, modifier = Modifier.weight(2f))
                                            Row(modifier = Modifier.weight(1f)) {
                                                ActiveWordsApp(
                                                    words = list,
                                                    onDelete = onDelete,
                                                    onMoveUp = onMoveUp,
                                                    onMoveDown = onMoveDown,
                                                    onChangeColor = onChangeColor,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                WordListApp(
                                                    words = allWordsList,
                                                    onAddWord = onAddWord,
                                                    onEdit = onEdit,
                                                    modifier = Modifier.weight(1f)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                            view
                        }
                    )
                }
            }
        }
    }
}
