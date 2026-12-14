package com.example.bit.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private val Mono = FontFamily.Monospace

val Typography = Typography(
    // Подписи индексов битов (9sp, Normal) — BitMatrix32, bitIndex
    displayLarge = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Normal,
        fontSize = 9.sp
    ),
    // Крупное DEC-значение в ValueDisplayCard (24sp, Bold)
    displaySmall = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp
    ),
    // Заголовок экрана "BIT-SYNTH // 32" (18sp, Bold)
    titleLarge = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp
    ),
    // HEX в ValueDisplayCard (18sp, SemiBold)
    titleMedium = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp
    ),
    // Цифры в клетках BitMatrix32, обычный режим (16sp, Bold)
    titleSmall = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp
    ),
    // Цифры в клетках BitMatrix32, compact (13sp, Bold)
    bodyLarge = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Bold,
        fontSize = 13.sp
    ),
    // DEC/HEX в заголовке RegisterBlock, RND/CLR (11sp, Normal)
    bodyMedium = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Normal,
        fontSize = 11.sp
    ),
    // BIN в ValueDisplayCard, подпись OutlinedTextField (12sp, Normal)
    bodySmall = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp
    ),
    // Заголовок RegisterBlock (12sp, Bold)
    labelLarge = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp
    ),
    // Текст кнопок TactileButton (12sp, Bold)
    labelMedium = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Bold,
        fontSize = 12.sp
    ),
    // Подзаголовок "INT32 HARDWARE INSPECTOR" (10sp, Normal)
    labelSmall = TextStyle(
        fontFamily = Mono,
        fontWeight = FontWeight.Normal,
        fontSize = 10.sp
    )
)