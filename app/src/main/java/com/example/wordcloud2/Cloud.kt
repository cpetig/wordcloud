package com.example.wordcloud2

import android.content.Context
import android.graphics.Canvas
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
//import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.util.AttributeSet
import android.util.Log
import android.view.View
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.viewinterop.AndroidView

data class Word (
    val word: String,
    //val frequency: Int,
    var x: Float,
    var y: Float,
    var width: Int,
    var height: Int,
    val textSize: Float = 50f,
    val color: UInt = 0xff000000u,
){}

class WordCloud(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val words = ArrayList<Word>()
    private val baseFont = 30f
    private val paint = Paint()

    init {
        //words = ArrayList<Word>();
    }

    fun setWords(words: List<ActiveWord>) {
        this.words.clear()
        if (words.isEmpty()) {
            invalidate()
            return
        }
        var index = 0
        val max = words.size
        for (word in words) {
            val scaleFactor = ((max - index).toDouble() / max.toDouble()).toFloat()
            val textSize = baseFont + scaleFactor * 50f
            paint.textSize = textSize
            val textBounds = Rect()
            paint.getTextBounds(word.text, 0, word.text.length, textBounds)
            this.words.add(
                Word(word.text, 0f, 0f, textBounds.width(), textBounds.height(), textSize, word.color)
            )
            index += 1
        }
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        if (words.isEmpty()) {
            return
        }

        // Calculate the center of the canvas
        val centerX = width / 2f
        val centerY = height / 2f

        // Sort the words in descending order of frequency
//        words.sortByDescending { it.frequency }

        // Place the most frequent word at the center of the canvas
        val mostFrequentWord = words[0]
        mostFrequentWord.x = centerX
        mostFrequentWord.y = centerY

        // Set the radius for the circle
        val radiusX = width / 4f
        val radiusY = height / 4f

        // Place the other words in an oval pattern around the most frequent word
        for (i in 1 until words.size) {
            val word = words[i]

            // Calculate the angle of the word based on its position in the oval
            val angle = (2 * Math.PI * i) / words.size

            // Calculate the x and y coordinates of the word based on its angle and the oval dimensions
            word.x = centerX + radiusX * Math.cos(angle).toFloat()
            word.y = centerY + radiusY * Math.sin(angle).toFloat()

            // Adjust word positions to avoid overlapping
            //adjustWordPosition(word, words.subList(0, i))
        }

        centerWordCloud()

        // Draw each word to the canvas at its calculated position
        for (word in words) {
            paint.textSize = word.textSize
            paint.color = word.color.toInt()
            Log.w("WordCloud", "word: ${word.word}, textSize: ${word.textSize}")
            canvas.drawText(word.word, word.x, word.y, paint)
        }
    }

    private fun centerWordCloud() {
        if (words.isEmpty()) {
            return
        }
        // get the highest point, lowest point, rightest point, and leftest point of the current words in the word cloud
        val extremePoints = findExtremePoints(words)

        // calculate the center point of the word cloud
        val centerX = (extremePoints.maxX + extremePoints.minX) / 2f
        val centerY = (extremePoints.maxY + extremePoints.minY) / 2f

        // calculate how much to adjust extreme points so that the word cloud is centered
        val adjustX = width / 2f - centerX
        val adjustY = height / 2f - centerY

        // adjust the position of each word
        for (word in words) {
            word.x += adjustX
            word.y += adjustY
        }
    }

    private fun findExtremePoints(words: List<Word>): Quadrilateral {
        var minX = Float.MAX_VALUE
        var minY = Float.MAX_VALUE
        var maxX = Float.MIN_VALUE
        var maxY = Float.MIN_VALUE

        for (word in words) {
            // Find the leftmost and rightmost points
            minX = minOf(minX, word.x)
            maxX = maxOf(maxX, word.x + word.width)

            // Find the highest and lowest points
            minY = minOf(minY, word.y - word.height)
            maxY = maxOf(maxY, word.y)
        }

        return Quadrilateral(minX, minY, maxX, maxY)
    }

    data class Quadrilateral(val minX: Float, val minY: Float, val maxX: Float, val maxY: Float)
}

@Composable
fun Cloud(entries: List<ActiveWord>, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        AndroidView(
            factory = {
                WordCloud(it, null)
            },
            update = {
                it.setWords(entries)
            }
        )
    }
}

@Preview
@Composable
private fun CloudPreview() {
    val list = listOf(
        ActiveWord("Abenteuer", 0xff009f00u),
        ActiveWord("Begeisterung", 0xffff00ffu),
        ActiveWord("Dankbarkeit", 0xff0000ffu),
        ActiveWord("Ehrlichkeit", 0xffff0000u),
    )
    Cloud(entries = list)
}
