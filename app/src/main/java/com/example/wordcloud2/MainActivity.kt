package com.example.wordcloud2

import android.os.Bundle
import android.widget.LinearLayout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.example.wordcloud2.ui.theme.WordCloud2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        val list = listOf<ActiveWord>(
            ActiveWord("Abenteuer", 0x00ff00 ),
            ActiveWord("Begeisterung", 0xff00ff ),
            ActiveWord("Dankbarkeit", 0x0000ff ),
            ActiveWord("Ehrlichkeit", 0xff0000 ),
        )
        //let area = findFramentById(R.id.)
        setContent {
            WordCloud2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                    ActiveWordsApp(list,
                        modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun ActiveWordsApp(words: List<ActiveWord>, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        for (word in words) {
        //item(words) { word: ActiveWord ->
//        words.forEach( word ->
            ActiveWordCard(
                entry = word,
                //modifier = modfier.padding(8.dp),
            )
        }
    }
}

@Composable
fun ActiveWordCard(entry: ActiveWord, modifier: Modifier = Modifier) {
    Card(modifier=modifier) {
        Column {
            Text(
                text = entry.text,
            )
        }
    }
}

@Preview
@Composable
private fun WordPreview() {
    ActiveWordCard(ActiveWord("Test", 0x1166ff))
}
