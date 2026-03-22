package com.example.happybirthday.src

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.happybirthday.ui.theme.CalculatorTheme
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.text.iterator

class Calculator : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CalculatorApp()
                }
            }
        }
    }
}

@Composable
fun CalculatorApp() {
    Column (modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Bottom
    ) {
        var expression by remember { mutableStateOf("") }
        var result by remember { mutableStateOf("") }

        CalculatorScreen(expression, result, modifier = Modifier.weight(1f))
        CalculatorButtons(
            expression,
            result,
            onExpressionChange = { expression = it },
            onResultChange = { result = it }
        )
    }
}

@Composable
fun CalculatorScreen(expression: String, result: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 32.dp, end = 16.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.End
    ) {
        Text(
            text = expression,
            fontSize = 24.sp,
            color = if (isSystemInDarkTheme()) Color.Gray else Color.DarkGray,
            textAlign = TextAlign.End,
        )
        Text(
            text = result,
            fontSize = 48.sp,
            color = if (isSystemInDarkTheme()) Color.White else Color.Black,
            textAlign = TextAlign.End,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun CalculatorButtons(expression: String, result: String, modifier: Modifier = Modifier,
                      onExpressionChange: (String) -> Unit,
                      onResultChange: (String) -> Unit) {
    val buttons = listOf(
        listOf("C", "DEL", "%", "/"),
        listOf("7", "8", "9", "*"),
        listOf("4", "5", "6", "-"),
        listOf("1", "2", "3", "+"),
        listOf("00","0", ".", "=")
    )
    val operators = listOf("%", "/", "*", "-", "+")

    buttons.forEach { row ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp, horizontal = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            row.forEach { symbol ->
                CalcButton(
                    symbol = symbol,
                    modifier = Modifier
                        .aspectRatio(1f)
                        .weight(1f),
                    onClick = {
                        // Tự động xóa nếu đã có kết quả mà nhập số mới
                        val currentExpression = if (result.isNotEmpty() && symbol !in operators && symbol != "DEL" && symbol != "=") {
                            onResultChange("")
                            ""
                        } else expression

                        when (symbol){
                            "C" -> {
                                onExpressionChange("")
                                onResultChange("")
                            }
                            "DEL" -> {
                                if (currentExpression.isNotEmpty()) onExpressionChange(currentExpression.dropLast(1))
                            }
                            "=" -> {
                                if (currentExpression.isNotEmpty()) {
                                    val finalResult = calcExpression(currentExpression)
                                    onResultChange(finalResult)
                                }
                            }
                            "%" -> {
                                // Cho phép chia liên tục cho 100 bằng cách kiểm tra cả số và dấu chấm
                                if (currentExpression.isNotEmpty() && (currentExpression.last().isDigit() || currentExpression.last() == '.')) {
                                    try {
                                        val valueStr = currentExpression.takeLastWhile { it.isDigit() || it == '.' }
                                        val newValue = BigDecimal(valueStr)
                                            .divide(BigDecimal(100), 10, RoundingMode.HALF_UP)
                                            .stripTrailingZeros()
                                            .toPlainString()
                                        onExpressionChange(currentExpression.dropLast(valueStr.length) + newValue)
                                    } catch (e: Exception) {}
                                }
                            }
                            else -> {
                                if (symbol in operators) {
                                    if (currentExpression.isNotEmpty()) {
                                        if (currentExpression.last().toString() in operators) {
                                            onExpressionChange(currentExpression.dropLast(1) + symbol)
                                        } else {
                                            onExpressionChange(currentExpression + symbol)
                                        }
                                    }
                                } else {
                                    onExpressionChange(currentExpression + symbol)
                                }
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun CalcButton(symbol: String, modifier: Modifier, onClick: () -> Unit) {
    val isDark = isSystemInDarkTheme()
    val backgroundColor = when (symbol) {
        "C" -> if (isDark) Color(0xFF5E3535) else Color(0xFFFFDADA)
        "/", "*", "-", "+" -> Color(0xFFE69500)
        "=" -> if (isDark) Color(0xFF2E7D32) else Color(0xFF3DDC84)
        else -> if (isDark) Color(0xFF373737) else Color(0xFFE0E0E0)
    }
    val contentColor = when (symbol) {
        "C" -> if (isDark) Color(0xFFFFB4AB) else Color(0xFFBA1A1A)
        "/", "*", "-", "+", "=" -> Color.White
        else -> if (isDark) Color.White else Color.Black
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clip(CircleShape)
            .background(backgroundColor)
            .clickable { onClick() }
    ) {
        Text(
            text = symbol,
            fontSize = 22.sp,
            fontWeight = FontWeight.Medium,
            color = contentColor
        )
    }
}

fun calcExpression(expression: String): String {
    var cleanExpr = expression
    while (cleanExpr.isNotEmpty() && "+-*/%".contains(cleanExpr.last())) {
        cleanExpr = cleanExpr.dropLast(1)
    }
    if (cleanExpr.isEmpty()) return ""

    return try {
        val tokens = mutableListOf<String>()
        var current = ""
        for (c in cleanExpr) {
            if (c.isDigit() || c == '.') current += c
            else {
                if (current.isNotEmpty()) tokens.add(current)
                tokens.add(c.toString())
                current = ""
            }
        }
        if (current.isNotEmpty()) tokens.add(current)

        // Nhân chia trước
        val afterMd = mutableListOf<String>()
        var i = 0
        while (i < tokens.size) {
            if (tokens[i] == "*" || tokens[i] == "/") {
                val left = BigDecimal(afterMd.removeAt(afterMd.size - 1))
                val right = BigDecimal(tokens[i + 1])
                val res = if (tokens[i] == "*") left.multiply(right)
                else left.divide(right, 8, RoundingMode.HALF_UP)
                afterMd.add(res.stripTrailingZeros().toPlainString())
                i += 2
            } else {
                afterMd.add(tokens[i])
                i++
            }
        }

        // Cộng trừ sau
        var result = BigDecimal(afterMd[0])
        var j = 1
        while (j < afterMd.size) {
            val op = afterMd[j]
            val next = BigDecimal(afterMd[j + 1])
            result = if (op == "+") result.add(next) else result.subtract(next)
            j += 2
        }
        result.stripTrailingZeros().toPlainString()
    } catch (e: Exception) { "Error" }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    CalculatorTheme {
        CalculatorApp()
    }
}