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
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val list = listOf(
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
                                                ActiveWordsApp(words = list, modifier = Modifier.weight(1f))
                                                Cloud(entries = list, modifier = Modifier.weight(1f))
                                            }
                                        } else {
                                            Column {
                                                ActiveWordsApp(words = list, modifier = Modifier.weight(1f))
                                                Cloud(entries = list, modifier = Modifier.weight(1f))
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
