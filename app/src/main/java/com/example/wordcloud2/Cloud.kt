package com.example.wordcloud2

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.util.AttributeSet
import android.util.Log
import android.view.View
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Print
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.graphics.withTranslation
import androidx.print.PrintHelper

data class Word (
    val word: String,
    //val frequency: Int,
    var x: Float,
    var y: Float,
    var width: Int,
    var height: Int,
    var midY: Int,
    var offsX: Int,
    val textSize: Float = 50f,
    var rotate: Boolean = false,
    val color: UInt = 0xff000000u,
){}

private fun drawOpenRect(canvas: Canvas, x: Float, y: Float, x2: Float, y2: Float, paint: Paint) {
    canvas.drawLine(x, y, x2, y, paint)
    canvas.drawLine(x2, y, x2, y2, paint)
    canvas.drawLine(x2, y2, x, y2, paint)
    canvas.drawLine(x, y2, x, y, paint)
}

class WordCloud(context: Context, attrs: AttributeSet?) : View(context, attrs) {
    private val words = ArrayList<Word>()
    private val baseFont = 20f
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
            val midY = textBounds.centerY()
            val offsX = textBounds.left
            this.words.add(
                Word(word.text, 0f, 0f, textBounds.width(), textBounds.height(), midY, offsX, textSize, false, word.color.toUInt())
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
        val scale = centerY / centerX

        // Place the most frequent word at the center of the canvas
        val mostFrequentWord = words[0]
        mostFrequentWord.x = centerX
        mostFrequentWord.y = centerY

        val turns = 20
        val rot = Math.PI * 2 * turns * 2 / width

        // Place the other words in an oval pattern around the most frequent word
        for (i in 1 until words.size) {
            val word = words[i]

            for (pos in 0 until width / 2) {
                word.x = (centerX + pos * Math.sin(pos * rot)).toFloat()
                word.y = (centerY + pos * scale * Math.cos(pos * rot)).toFloat()

                val ovlp = overlaps(words, i, word)
                if (ovlp == 0) {
                    break
                }
                if (ovlp < 0) {
                    word.rotate = true
                    break
                }
            }
        }

        centerWordCloud()

        // Draw each word to the canvas at its calculated position
        for (word in words) {
            paint.textSize = word.textSize
            paint.color = word.color.toInt()
            Log.w("WordCloud", "word: ${word.word}, textSize: ${word.textSize}")
            if (word.rotate) {
                canvas.withTranslation(word.x, word.y) {
                    rotate(270f)
                    drawText(word.word, -word.width / 2f - word.offsX, - word.midY.toFloat(), paint)
                }
            } else {
                canvas.drawText(word.word, word.x - word.width/2 - word.offsX, word.y - word.midY, paint)
            }
        }
    }

    private fun overlaps_sub(words: List<Word>, index: Int, word: Word): Boolean {
        for (i in 0 until index) {
            val otherWord = words[i]
            val eff_width = if (otherWord.rotate) {
                otherWord.height
            } else {
                otherWord.width
            }
            val eff_height = if (otherWord.rotate) {
                otherWord.width
            } else {
                otherWord.height
            }
            // we calculate with half width
            val dx = (word.x - otherWord.x) * 2
            val dy = (word.y - otherWord.y) * 2
            var overlap_x = false
            if (dx < 0) {
                if (dx + word.width + eff_width > 0) {
                    overlap_x = true
                }
            } else {
                if (dx - word.width - eff_width < 0) {
                    overlap_x = true
                }
            }
            if (overlap_x) {
                if (dy < 0) {
                    if (dy + word.height + eff_height > 0) {
                        return true
                    }
                } else {
                    if (dy - word.height - eff_height < 0) {
                        return true
                    }
                }
            }
        }
        return false
    }

    private fun overlaps(words: List<Word>, index: Int, word: Word): Int {
        if (overlaps_sub(words, index, word)) {
            if (overlaps_sub(words, index, Word("", word.x, word.y, word.height, word.width, 0, 0, 0f, true, 0u))) {
                return 1
            }
            else {
                return -1
            }
        } else {
            return 0
        }
    }

    private fun centerWordCloud() {
        if (words.isEmpty()) {
            return
        }
        val extremePoints = findExtremePoints(words)

        val centerX = (extremePoints.maxX + extremePoints.minX) / 2f
        val centerY = (extremePoints.maxY + extremePoints.minY) / 2f

        val adjustX = width / 2f - centerX
        val adjustY = height / 2f - centerY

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
            val eff_width = if (word.rotate) {
                word.height / 2
            } else {
                word.width / 2
            }
            val eff_height = if (word.rotate) {
                word.width / 2
            } else {
                word.height / 2
            }

            minX = minOf(minX, word.x - eff_width)
            maxX = maxOf(maxX, word.x + eff_width)

            minY = minOf(minY, word.y - eff_height)
            maxY = maxOf(maxY, word.y + eff_height)
        }

        return Quadrilateral(minX, minY, maxX, maxY)
    }

    data class Quadrilateral(val minX: Float, val minY: Float, val maxX: Float, val maxY: Float)
}

@Composable
fun Cloud(entries: List<ActiveWord>, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val wordCloud = remember { WordCloud(context, null) }

    Box(modifier = modifier) {
        Card(
            modifier = Modifier.fillMaxSize(),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            AndroidView(
                factory = { wordCloud },
                update = {
                    it.setWords(entries)
                }
            )
        }
        FloatingActionButton(
            onClick = {
                if (PrintHelper.systemSupportsPrint()) {
                    val bitmap = Bitmap.createBitmap(wordCloud.width, wordCloud.height, Bitmap.Config.ARGB_8888)
                    val canvas = Canvas(bitmap)
                    wordCloud.draw(canvas)

                    PrintHelper(context).apply {
                        scaleMode = PrintHelper.SCALE_MODE_FIT
                    }.printBitmap("WordCloud-print", bitmap)
                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        ) {
            Icon(
                Icons.Filled.Print,
                contentDescription = "Print the cloud",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Preview
@Composable
private fun CloudPreview() {
    val list = listOf(
        ActiveWord("Abenteuer", 0xff009f00.toInt()),
        ActiveWord("Begeisterung", 0xffff00ffu.toInt()),
        ActiveWord("Dankbarkeit", 0xff0000ffu.toInt()),
        ActiveWord("Ehrlichkeit", 0xffff0000u.toInt()),
    )
    Cloud(entries = list)
}
