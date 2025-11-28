package com.example.wordcloud2

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class WordList(
    val words: List<String>,
)

@Composable
fun WordListApp(
    wordList: WordList,
    onAddWord: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        LazyColumn(Modifier.fillMaxSize()) {
            items(wordList.words) { word ->
                WordCard(word = word, onAddWord = { onAddWord(word) })
            }
        }
        FloatingActionButton(
            onClick = { /* TODO: Implement edit action */ },
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(16.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.edit),
                contentDescription = "Edit word list"
            )
        }
    }
}

@Composable
fun WordCard(
    word: String,
    onAddWord: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Row {
            Text(text = word, fontSize = 20.sp)
            IconButton(onClick = onAddWord) {
                Icon(
                    painter = painterResource(id = R.drawable.circleplus),
                    contentDescription = "Add to list",
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
