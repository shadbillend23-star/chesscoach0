
package com.shad.chesscoach

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                var fen by remember {
                    mutableStateOf(
                        "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1"
                    )
                }
                var depth by remember { mutableFloatStateOf(12f) }
                var result by remember {
                    mutableStateOf("أدخل وضعية الشطرنج لبدء التحليل.")
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Text(
                        "Chess Coach ♟",
                        style = MaterialTheme.typography.headlineLarge
                    )

                    Text("محلل الشطرنج بمحرك Stockfish")

                    OutlinedTextField(
                        value = fen,
                        onValueChange = { fen = it },
                        label = { Text("FEN") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 3
                    )

                    Text("عمق التحليل: ${depth.toInt()}")

                    Slider(
                        value = depth,
                        onValueChange = { depth = it },
                        valueRange = 8f..20f,
                        steps = 11
                    )

                    Button(
                        onClick = {
                            result = "تم إدخال الوضعية. سنربط محرك Stockfish في الخطوة التالية."
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("حلّل الوضعية")
                    }

                    HorizontalDivider()

                    Text("نتيجة التحليل")
                    Text(result)
                }
            }
        }
    }
}
