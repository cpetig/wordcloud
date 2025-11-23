package com.example.wordcloud2

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun Cloud(entries: List<ActiveWord>, modifier: Modifier = Modifier) {
    Card(modifier=modifier) {
        Column {
            Text(
                text = "Cloud",
            )
        }
    }
}
