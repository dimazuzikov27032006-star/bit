package com.example.bit.ui.theme

import androidx.compose.ui.graphics.Color

object BitColors {
    val ChassisDark = Color(0xFF121417)      // Корпус прибора (фон экрана)
    val PanelSurface = Color(0xFF1C2026)     // Утопленные панели
    val PanelBorder = Color(0xFF2E343D)      // Рамки блоков
    val BitOff = Color(0xFF232830)           // Выключенный бит (0)
    val BitOn = Color(0xFF00E676)            // Включенный бит (1) — фосфорный зелёный
    val BitSignOn = Color(0xFFFF5252)        // 31-й знаковый бит (MSB) — красный
    val ResultBitOn = Color(0xFFFFB300)      // Бит результата АЛУ — янтарный неон
    val TextPrimary = Color(0xFFF1F5F9)      // Основной белый текст
    val TextMuted = Color(0xFF8A94A6)        // Подписи индексов и байтов
    val AccentButton = Color(0xFF2979FF)     // Акцентные кнопки операций
}
