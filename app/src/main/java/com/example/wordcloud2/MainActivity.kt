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
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.wordcloud2.ui.theme.WordCloud2Theme

class MainActivity : ComponentActivity() {
    private val allWords: WordList
    private val list: List<ActiveWord>

    init {
        allWords = WordList(listOf(
            "Abenteuer",
            "Abwechslung",
            "Achtsamkeit",
            "Ästhetik",
            "Akzeptanz",
            "Anerkennung",
            "Anstand",
            "Ausgeglichenheit",
            "Austausch",
            "Authentizität",
            "Begeisterung",
            "Beliebtheit",
            "Berühmtheit",
            "Bescheidenheit",
            "Beziehungen",
            "Bildung",
            "Dankbarkeit",
            "Demokratie",
            "Demut",
            "Direktheit",
            "Diskretion",
            "Disziplin",
            "Diversität",
            "Ehre",
            "Ehrlichkeit",
            "Eigenständigkeit",
            "Einen Unterschied machen",
            "Einfachheit",
            "Einfallsreichtum",
            "Einfluss",
            "Einzigartigkeit",
            "Empathie",
            "Energie",
            "Entspannung",
            "Erfahrung",
            "Erfolg",
            "Fairness",
            "Familie",
            "Fantasie",
            "Fleiß",
            "Flexibilität",
            "Freiheit",
            "Freude",
            "Freundlichkeit",
            "Freundschaft",
            "Frieden",
            "Fülle",
            "Gelassenheit",
            "Genuss",
            "Genügsamkeit",
            "Gerechtigkeit",
            "Geselligkeit",
            "Gesundheit",
            "Glaube",
            "Glaubwürdigkeit",
            "Großzügigkeit",
            "Güte",
            "Harmonie",
            "Heilung",
            "Heiterkeit",
            "Herzlichkeit",
            "Humor",
            "Klarheit",
            "Konformität",
            "Kontrolle",
            "Kreativität",
            "Lebendigkeit",
            "Leichtigkeit",
            "Leidenschaft",
            "Lernen",
            "Liebe",
            "Loyalität",
            "Minimalismus",
            "Mitgefühl",
            "Mut",
            "Nachhaltigkeit",
            "Neugierde",
            "Nächstenliebe",
            "Offenheit",
            "Optimismus",
            "Ordnung",
            "Persönliches Wachstum",
            "Pünktlichkeit",
            "Religion",
            "Respekt",
            "Risikobereitschaft",
            "Romantik",
            "Ruhe",
            "Ruhm",
            "Schönheit",
            "Selbsterkenntnis",
            "Selbstvertrauen",
            "Sicherheit",
            "Sinn",
            "Sorgfalt",
            "Spaß",
            "Spiritualität",
            "Sportlichkeit",
            "Stille",
            "Teamgeist",
            "Teilen",
            "Toleranz",
            "Unabhängigkeit",
            "Verantwortung",
            "Vertrauen",
            "Wahrheit",
            "Weisheit",
            "Weiterentwicklung",
            "Wertschätzung",
            "Wissen",
            "Wohlstand",
            "Zuverlässigkeit",
            "Zuversicht",
        ))
        list = listOf(
            ActiveWord("Abenteuer", 0xff009f00u),
            ActiveWord("Begeisterung", 0xffff00ffu),
            ActiveWord("Dankbarkeit", 0xff0000ffu),
            ActiveWord("Ehrlichkeit", 0xffff0000u),
            ActiveWord("Abenteuer", 0xff009f00u),
            ActiveWord("Begeisterung", 0xffff00ffu),
            ActiveWord("Dankbarkeit", 0xff0000ffu),
            ActiveWord("Ehrlichkeit", 0xffff0000u),
            ActiveWord("Abenteuer", 0xff009f00u),
            ActiveWord("Begeisterung", 0xffff00ffu),
            ActiveWord("Dankbarkeit", 0xff0000ffu),
            ActiveWord("Ehrlichkeit", 0xffff0000u),
        )
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WordCloud2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AndroidView(
                        modifier = Modifier.padding(innerPadding),
                        factory = { context ->
                            val root = FrameLayout(context)
                            val view = android.view.LayoutInflater.from(context)
                                .inflate(R.layout.main_panel, root, false)
                            view.findViewById<ComposeView>(R.id.compose_view).setContent {
                                WordCloud2Theme {
                                    BoxWithConstraints {
                                        if (this.maxWidth > 800.dp) {
                                            Row {
                                                Cloud(entries = list, modifier = Modifier.weight(1f))
                                                Column(modifier = Modifier.weight(0.5f)) {
                                                    ActiveWordsApp(words = list, modifier = Modifier.weight(1f))
                                                    WordListApp(wordList = allWords, modifier = Modifier.weight(1f))
                                                }
                                            }
                                        } else {
                                            Column {
                                                Cloud(entries = list, modifier = Modifier.weight(1f))
                                                Row(modifier = Modifier.weight(0.5f)) {
                                                    ActiveWordsApp(words = list, modifier = Modifier.weight(1f))
                                                    WordListApp(wordList = allWords, modifier = Modifier.weight(1f))
                                                }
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
