package com.example.wordcloud2

import android.os.Parcelable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.ColorLens
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.parcelize.Parcelize

@Parcelize
data class ActiveWord(
    val text: String,
    val color: Int,
) : Parcelable

@Composable
fun ActiveWordsApp(
    words: List<ActiveWord>,
    onDelete: (ActiveWord) -> Unit,
    onMoveUp: (ActiveWord) -> Unit,
    onMoveDown: (ActiveWord) -> Unit,
    onChangeColor: (ActiveWord) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(words) { word ->
            ActiveWordCard(
                entry = word,
                onDelete = { onDelete(word) },
                onMoveUp = { onMoveUp(word) },
                onMoveDown = { onMoveDown(word) },
                onChangeColor = { onChangeColor(word) }
            )
        }
    }
}

@Composable
fun ActiveWordCard(
    entry: ActiveWord,
    onDelete: () -> Unit,
    onMoveUp: () -> Unit,
    onMoveDown: () -> Unit,
    onChangeColor: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onMoveUp) {
                Icon(
                    Icons.Filled.ArrowUpward,
                    contentDescription = "More important",
                    modifier = Modifier.size(20.dp)
                )
            }
            IconButton(onClick = onMoveDown) {
                Icon(
                    Icons.Filled.ArrowDownward,
                    contentDescription = "Less important",
                    modifier = Modifier.size(20.dp)
                )
            }
            Text(
                text = entry.text,
                color = Color(entry.color),
                fontSize = 20.sp,
                modifier = Modifier.weight(1f)
            )
            IconButton(onClick = onChangeColor) {
                Icon(
                    Icons.Filled.ColorLens,
                    contentDescription = "Random Color",
                    modifier = Modifier.size(24.dp)
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    painter = painterResource(id = R.drawable.delete),
                    contentDescription = "Remove from list",
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Preview
@Composable
private fun WordPreview() {
    ActiveWordCard(
        ActiveWord("Test", 0xff1166ff.toInt()),
        onDelete = {},
        onMoveUp = {},
        onMoveDown = {},
        onChangeColor = {}
    )
}
