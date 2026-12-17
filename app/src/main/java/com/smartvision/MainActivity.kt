package com.smartvision

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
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
        setContent { SmartVisionApp() }
    }
}

@Composable
fun SmartVisionApp() {
    var textSize by remember { mutableFloatStateOf(22f) }
    var zoom by remember { mutableFloatStateOf(1f) }
    var bold by remember { mutableStateOf(false) }

    val fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal

    MaterialTheme(colorScheme = darkColorScheme(primary = Cyan)) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Navy
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Column {
                    Text(
                        "SMART VISION",
                        color = Cyan,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "PERSONAL READING ASSISTANT",
                        color = SoftText,
                        fontSize = 11.sp,
                        letterSpacing = 2.sp
                    )
                }

                HorizontalDivider(color = Panel)

                Text(
                    "Reading comfort",
                    color = Color.White,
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
                            "LIVE READING PREVIEW",
                            color = Cyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(190.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color.White)
                                .clipToBounds()
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                                    .graphicsLayer {
                                        scaleX = zoom
                                        scaleY = zoom
                                        transformOrigin = TransformOrigin(0f, 0f)
                                    },
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Text(
                                    "Reading made comfortable",
                                    color = Navy,
                                    fontSize = textSize.sp,
                                    fontWeight = fontWeight
                                )
                                Text(
                                    "Adjust the settings to find your preferred reading experience.",
                                    color = Navy,
                                    fontSize = (textSize * 0.72f).sp,
                                    fontWeight = fontWeight
                                )
                                Text(
                                    "Smart Vision helps improve reading comfort.",
                                    color = Navy,
                                    fontSize = (textSize * 0.72f).sp,
                                    fontWeight = fontWeight
                                )
                            }
                        }

                        Text(
                            "Text size: ${textSize.toInt()} sp",
                            color = SoftText,
                            fontWeight = fontWeight
                        )
                        Slider(
                            value = textSize,
                            onValueChange = { textSize = it },
                            valueRange = 16f..32f
                        )

                        Text(
                            "Preview zoom: ${"%.1f".format(zoom)}x",
                            color = SoftText,
                            fontWeight = fontWeight
                        )
                        Slider(
                            value = zoom,
                            onValueChange = { zoom = it },
                            valueRange = 1f..2f
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                "Bold all preview text",
                                color = Color.White,
                                fontWeight = fontWeight
                            )
                            Switch(
                                checked = bold,
                                onCheckedChange = { bold = it }
                            )
                        }
                    }
                }

                Text(
                    "Your vision profile",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = fontWeight
                )

                Text(
                    "Right eye  •  Left eye",
                    color = SoftText,
                    fontWeight = fontWeight
                )

                Text(
                    "Prototype 0.1.1 • Reading comfort only",
                    color = SoftText,
                    fontSize = 11.sp
                )
            }
        }
    }
}
