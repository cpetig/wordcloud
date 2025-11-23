package com.example.wordcloud2

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

data class ActiveWord(
    val text:String,
    val color:UInt,
)

@Composable
fun ActiveWordsApp(words: List<ActiveWord>, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        for (word in words) {
            ActiveWordCard(
                entry = word,
            )
        }
    }
}

@Composable
fun ActiveWordCard(entry: ActiveWord, modifier: Modifier = Modifier) {
    Card(modifier=modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { /*TODO*/ }) {
                Icon(
                    painter = painterResource(id = R.drawable.arrowup),
                    contentDescription = "More important",
                )
            }
            IconButton(onClick = { /*TODO*/ }) {
                Icon(
                    painter = painterResource(id = R.drawable.arrowdown),
                    contentDescription = "Less important",
                )
            }
            Text(
                text = entry.text,
                color = Color(entry.color.toInt()),
                fontSize = 25.sp,
            )
            IconButton(onClick = { /*TODO*/ }) {
                Icon(
                    painter = painterResource(id = R.drawable.delete),
                    contentDescription = "Remove from list",
                )
            }
        }
    }
}

@Preview
@Composable
private fun WordPreview() {
    ActiveWordCard(ActiveWord("Test", 0xff1166ffu))
}
