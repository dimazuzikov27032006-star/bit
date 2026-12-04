package com.example.bit

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bit.ui.theme.BitColors
import kotlin.random.Random

@Composable
fun SingleRegisterScreen() {
    var value: Int by remember { mutableIntStateOf(13) }
    var inputText by remember(value) { mutableStateOf(value.toString()) }

    ValueDisplayCard(value = value, accentColor = BitColors.BitOn)

    OutlinedTextField(
        value = inputText,
        onValueChange = { text ->
            inputText = text
            text.toIntOrNull()?.let { parsed ->
                value = parsed
            }
        },
        label = {
            Text(
                "Ввод DEC (от -2147483648 до 2147483647)",
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp
            )
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = BitColors.TextPrimary,
            unfocusedTextColor = BitColors.TextPrimary,
            focusedBorderColor = BitColors.BitOn,
            unfocusedBorderColor = BitColors.PanelBorder,
            focusedLabelColor = BitColors.BitOn,
            unfocusedLabelColor = BitColors.TextMuted
        )
    )

    BitMatrix32(
        value = value,
        activeColor = BitColors.BitOn,
        readOnly = false,
        onToggleBit = { bitIndex ->
            value = value xor (1 shl bitIndex)
        }
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TactileButton(
            text = "СБРОС",
            modifier = Modifier.weight(1f),
            containerColor = BitColors.PanelSurface,
            contentColor = BitColors.BitSignOn,
            onClick = { value = 0 }
        )
        TactileButton(
            text = "СЛУЧАЙНОЕ",
            modifier = Modifier.weight(1.2f),
            containerColor = BitColors.PanelSurface,
            contentColor = BitColors.TextPrimary,
            onClick = { value = Random.nextInt() }
        )
        TactileButton(
            text = "NOT (~)",
            modifier = Modifier.weight(1f),
            containerColor = BitColors.AccentButton,
            contentColor = Color.White,
            onClick = { value = value.inv() }
        )
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        TactileButton(
            text = "<< 1",
            modifier = Modifier.weight(1f),
            containerColor = BitColors.PanelSurface,
            contentColor = BitColors.BitOn,
            onClick = { value = value shl 1 }
        )
        TactileButton(
            text = ">> 1 (знак)",
            modifier = Modifier.weight(1.2f),
            containerColor = BitColors.PanelSurface,
            contentColor = BitColors.BitOn,
            onClick = { value = value shr 1 }
        )
        TactileButton(
            text = ">>> 1 (логич)",
            modifier = Modifier.weight(1.3f),
            containerColor = BitColors.PanelSurface,
            contentColor = BitColors.BitOn,
            onClick = { value = value ushr 1 }
        )
    }
}
