package com.example.wordcloud2

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

data class WordList(
    val words: List<String>,
)

@Composable
fun WordListApp(wordList: WordList, modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier) {
        items(wordList.words) { word ->
            WordCard(word)
        }
    }
}

@Composable
fun WordCard(word: String, modifier: Modifier = Modifier) {
    Card(modifier=modifier) {
        Text(text = word)
    }
}
