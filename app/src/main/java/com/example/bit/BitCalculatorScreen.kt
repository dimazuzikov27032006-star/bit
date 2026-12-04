package com.example.bit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.bit.ui.theme.BitColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BitCalculatorScreen() {
    var mode by remember { mutableStateOf(ScreenMode.REGISTER) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BitColors.ChassisDark)
            .statusBarsPadding()
            .padding(14.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "BIT-SYNTH // 32",
                    color = BitColors.BitOn,
                    fontFamily = FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(
                    text = "INT32 HARDWARE INSPECTOR",
                    color = BitColors.TextMuted,
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp
                )
            }

            SingleChoiceSegmentedButtonRow {
                ScreenMode.entries.forEachIndexed { index, item ->
                    SegmentedButton(
                        selected = mode == item,
                        onClick = { mode = item },
                        shape = SegmentedButtonDefaults.itemShape(index, ScreenMode.entries.size),
                        colors = SegmentedButtonDefaults.colors(
                            activeContainerColor = BitColors.BitOn,
                            activeContentColor = BitColors.ChassisDark,
                            inactiveContainerColor = BitColors.PanelSurface,
                            inactiveContentColor = BitColors.TextMuted
                        )
                    ) {
                        Text(
                            text = item.title,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        when (mode) {
            ScreenMode.REGISTER -> SingleRegisterScreen()
            ScreenMode.ALU -> AluScreen()
        }
    }
}
