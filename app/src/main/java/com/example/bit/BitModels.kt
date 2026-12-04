package com.example.bit

enum class ScreenMode(val title: String) {
    REGISTER("РЕГИСТР 32-BIT"),
    ALU("АЛУ: A op B")
}

enum class BitwiseOp(val label: String) {
    AND("AND (&)"),
    OR("OR (|)"),
    XOR("XOR (^)")
}
