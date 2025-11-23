package com.example.wordcloud2

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

data class ActiveWord(
    val text:String,
    val color:UInt,
)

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
    ActiveWordCard(ActiveWord("Test", 0xff1166ffu))
}
