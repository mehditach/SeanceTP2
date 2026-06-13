package com.example.seancetp2

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorScreen() {
    var expression by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    val buttons = listOf(
        "AC", "+/-", "%", "/",
        "7", "8", "9", "x",
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "DEL", "="
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp),
        horizontalAlignment = Alignment.End
    ) {
        Spacer(modifier = Modifier.weight(1f))

        // Expression
        Text(
            text = expression,
            fontSize = 28.sp,
            color = Color.Gray,
            textAlign = TextAlign.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Result
        Text(
            text = result,
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Buttons Grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(4.dp)
        ) {
            items(buttons) { btn ->
                CalcButton(
                    label = btn,
                    onClick = {
                        when (btn) {
                            "AC" -> {
                                expression = ""
                                result = ""
                            }
                            "DEL" -> {
                                if (expression.isNotEmpty())
                                    expression = expression.dropLast(1)
                            }
                            "=" -> {
                                try {
                                    result = Calculator.evaluate(expression).toString()
                                } catch (e: Exception) {
                                    result = "Error"
                                }
                            }
                            else -> expression += btn
                        }
                    },
                    color = when (btn) {
                        "AC", "+/-", "%" -> Color(0xFFD4D4D2)
                        "/", "x", "-", "+", "=" -> Color(0xFFFF9500)
                        else -> Color(0xFF333333)
                    },
                    textColor = when (btn) {
                        "AC", "+/-", "%" -> Color.Black
                        else -> Color.White
                    }
                )
            }
        }
    }
}

@Composable
fun CalcButton(
    label: String,
    onClick: () -> Unit,
    color: Color,
    textColor: Color
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .padding(4.dp)
            .height(48.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = MaterialTheme.shapes.extraLarge
    ) {
        Text(
            text = label,
            fontSize = 20.sp,
            color = textColor,
            fontWeight = FontWeight.Bold
        )
    }
}