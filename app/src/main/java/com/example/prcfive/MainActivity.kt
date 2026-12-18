package com.example.prcfive

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        val sampleWords = listOf("ANDROID", "COMPOSE", "KOTLIN", "PROJECT", "ABROR")
                        Greeting(words = sampleWords)
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(words: List<String>) {
    Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        words.forEachIndexed { rowIndex, word ->
            val isEvenRow = (rowIndex + 1) % 2 == 0

            val highlightedCharIndices = remember(word, rowIndex) {
                if (isEvenRow) {
                    val picked = word.indices.filter { Random.nextBoolean() }.toSet()
                    if (picked.isEmpty() && word.isNotEmpty()) {
                        setOf(Random.nextInt(word.length))
                    } else {
                        picked
                    }
                } else {
                    emptySet()
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                word.forEachIndexed { charIndex, char ->
                    val boxBackgroundColor = when {
                        !isEvenRow -> MaterialTheme.colorScheme.primary
                        charIndex in highlightedCharIndices -> Color.Yellow
                        else -> Color.Gray
                    }

                    val letterColor = if (boxBackgroundColor == Color.Yellow) Color.Black else Color.White

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .background(boxBackgroundColor),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = char.toString(),
                            color = letterColor,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MaterialTheme {
        Greeting(words = listOf("COMPOSE", "KOTLIN", "ANDROID", "DESIGN"))
    }
}