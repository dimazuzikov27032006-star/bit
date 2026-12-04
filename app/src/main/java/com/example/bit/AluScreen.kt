package com.example.bit

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bit.ui.theme.BitColors
import kotlin.random.Random

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AluScreen() {
    var regA: Int by remember { mutableIntStateOf(0b11001010) }
    var regB: Int by remember { mutableIntStateOf(0b10101100) }
    var selectedOp by remember { mutableStateOf(BitwiseOp.AND) }

    val result = when (selectedOp) {
        BitwiseOp.AND -> regA and regB
        BitwiseOp.OR -> regA or regB
        BitwiseOp.XOR -> regA xor regB
    }

    RegisterBlock(
        title = "РЕГИСТР A",
        value = regA,
        activeColor = BitColors.BitOn,
        readOnly = false,
        onToggleBit = { bit -> regA = regA xor (1 shl bit) },
        onRandom = { regA = Random.nextInt() },
        onClear = { regA = 0 }
    )

    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        BitwiseOp.entries.forEachIndexed { index, op ->
            SegmentedButton(
                selected = selectedOp == op,
                onClick = { selectedOp = op },
                shape = SegmentedButtonDefaults.itemShape(index, BitwiseOp.entries.size),
                colors = SegmentedButtonDefaults.colors(
                    activeContainerColor = BitColors.AccentButton,
                    activeContentColor = Color.White,
                    inactiveContainerColor = BitColors.PanelSurface,
                    inactiveContentColor = BitColors.TextPrimary
                )
            ) {
                Text(
                    text = op.label,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    RegisterBlock(
        title = "РЕГИСТР B",
        value = regB,
        activeColor = BitColors.BitOn,
        readOnly = false,
        onToggleBit = { bit -> regB = regB xor (1 shl bit) },
        onRandom = { regB = Random.nextInt() },
        onClear = { regB = 0 }
    )

    RegisterBlock(
        title = "РЕЗУЛЬТАТ (A ${selectedOp.name} B) — READ ONLY",
        value = result,
        activeColor = BitColors.ResultBitOn,
        readOnly = true,
        onToggleBit = {}
    )
}

@Composable
private fun RegisterBlock(
    title: String,
    value: Int,
    activeColor: Color,
    readOnly: Boolean,
    onToggleBit: (Int) -> Unit,
    onRandom: (() -> Unit)? = null,
    onClear: (() -> Unit)? = null
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BitColors.PanelSurface, RoundedCornerShape(12.dp))
            .border(
                width = if (readOnly) 1.5.dp else 1.dp,
                color = if (readOnly) activeColor else BitColors.PanelBorder,
                shape = RoundedCornerShape(12.dp)
            )
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                color = if (readOnly) activeColor else BitColors.TextPrimary,
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            Text(
                text = "DEC: $value | 0x${value.toUInt().toString(16).uppercase().padStart(8, '0')}",
                color = if (readOnly) activeColor else BitColors.TextMuted,
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp
            )
        }

        BitMatrix32(
            value = value,
            activeColor = activeColor,
            readOnly = readOnly,
            onToggleBit = onToggleBit,
            compact = true
        )

        if (!readOnly && onRandom != null && onClear != null) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onRandom, contentPadding = PaddingValues(horizontal = 8.dp)) {
                    Text("RND", color = BitColors.TextPrimary, fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                }
                TextButton(onClick = onClear, contentPadding = PaddingValues(horizontal = 8.dp)) {
                    Text("CLR", color = BitColors.BitSignOn, fontFamily = FontFamily.Monospace, fontSize = 11.sp)
                }
            }
        }
    }
}
