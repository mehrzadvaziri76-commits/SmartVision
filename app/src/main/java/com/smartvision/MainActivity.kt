package com.smartvision

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF071827)
private val Panel = Color(0xFF102B3B)
private val Cyan = Color(0xFF4DE2D0)
private val SoftText = Color(0xFFA8C4D2)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartVisionApp()
        }
    }
}

@Composable
fun SmartVisionApp() {
    var textSize by remember { mutableFloatStateOf(22f) }
    var zoom by remember { mutableFloatStateOf(2f) }
    var bold by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Cyan,
            background = Navy,
            surface = Panel,
            onPrimary = Navy,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Navy
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(22.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "SMART VISION",
                        color = Cyan,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "PERSONAL READING ASSISTANT",
                        color = SoftText,
                        fontSize = 11.sp,
                        letterSpacing = 2.sp
                    )
                }

                HorizontalDivider(color = Panel)

                Text(
                    text = "Reading comfort",
                    fontSize = 23.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Card(
                    colors = CardDefaults.cardColors(containerColor = Panel),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(
                            text = "LIVE READING PREVIEW",
                            color = Cyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Surface(
                            color = Color.White,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "Reading made comfortable",
                                    color = Navy,
                                    fontSize = textSize.sp,
                                    fontWeight = if (bold) FontWeight.Bold
                                                 else FontWeight.Medium
                                )
                                Text(
                                    text = "Adjust the settings to find your preferred reading experience.",
                                    color = Navy,
                                    fontSize = (textSize * 0.72f).sp
                                )
                            }
                        }

                        Text("Text size: ${textSize.toInt()} sp", color = SoftText)
                        Slider(
                            value = textSize,
                            onValueChange = { textSize = it },
                            valueRange = 16f..32f
                        )

                        Text("Magnification: ${"%.1f".format(zoom)}x", color = SoftText)
                        Slider(
                            value = zoom,
                            onValueChange = { zoom = it },
                            valueRange = 2f..5f
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Bold text", color = Color.White)
                            Switch(
                                checked = bold,
                                onCheckedChange = { bold = it }
                            )
                        }
                    }
                }

                Text(
                    text = "Your vision profile",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "Right eye  •  Left eye",
                    color = SoftText,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Prototype 0.1.0  •  Reading comfort only",
                    color = SoftText,
                    fontSize = 11.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}
