package com.example.bit

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.bit.ui.theme.BitColors

@Composable
fun ValueDisplayCard(value: Int, accentColor: Color) {
    val hexString = "0x" + value.toUInt().toString(16).uppercase().padStart(8, '0')
    val binRaw = value.toUInt().toString(2).padStart(32, '0')
    val binFormatted = binRaw.chunked(8).joinToString(" ")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(BitColors.PanelSurface, RoundedCornerShape(14.dp))
            .border(1.dp, BitColors.PanelBorder, RoundedCornerShape(14.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = "DEC: $value",
            style = MaterialTheme.typography.displaySmall,
            color = accentColor
        )
        Text(
            text = "HEX: $hexString",
            style = MaterialTheme.typography.titleMedium,
            color = BitColors.TextPrimary
        )
        Text(
            text = "BIN: $binFormatted",
            style = MaterialTheme.typography.bodySmall,
            color = BitColors.TextMuted
        )
    }
}

@Composable
fun BitMatrix32(
    value: Int,
    activeColor: Color,
    readOnly: Boolean,
    onToggleBit: (Int) -> Unit,
    compact: Boolean = false
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(if (compact) 4.dp else 8.dp)
    ) {
        for (row in 0 until 4) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                for (col in 0 until 8) {
                    val bitIndex = 31 - (row * 8 + col)
                    val bit = (value shr bitIndex) and 1
                    val isSet = bit == 1

                    val cellColor = when {
                        !isSet -> BitColors.BitOff
                        bitIndex == 31 && !readOnly -> BitColors.BitSignOn
                        else -> activeColor
                    }

                    val animatedBg by animateColorAsState(targetValue = cellColor, label = "bitAnim")

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .aspectRatio(if (compact) 1.15f else 0.9f)
                            .clip(RoundedCornerShape(6.dp))
                            .background(animatedBg)
                            .border(
                                width = 1.dp,
                                color = if (isSet) Color.White.copy(alpha = 0.4f) else BitColors.PanelBorder,
                                shape = RoundedCornerShape(6.dp)
                            )
                            .then(
                                if (!readOnly) Modifier.clickable { onToggleBit(bitIndex) } else Modifier
                            ),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = bit.toString(),
                            style = if (compact)
                                MaterialTheme.typography.bodyLarge
                            else
                                MaterialTheme.typography.titleSmall,
                            color = if (isSet) BitColors.ChassisDark else BitColors.TextPrimary
                        )
                        if (!compact) {
                            Text(
                                text = bitIndex.toString(),
                                style = MaterialTheme.typography.displayLarge,
                                color = if (isSet) BitColors.ChassisDark.copy(alpha = 0.7f) else BitColors.TextMuted
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TactileButton(
    text: String,
    modifier: Modifier = Modifier,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier.height(46.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor
        ),
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium
        )
    }
}