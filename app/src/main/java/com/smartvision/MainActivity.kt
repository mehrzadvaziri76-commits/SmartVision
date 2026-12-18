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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import androidx.datastore.preferences.core.edit
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer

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

    val context = androidx.compose.ui.platform.LocalContext.current
    val scope = rememberCoroutineScope()

    var rightSph by remember { mutableStateOf("") }
    var rightCyl by remember { mutableStateOf("") }
    var rightAxis by remember { mutableStateOf("") }
    var rightAdd by remember { mutableStateOf("") }

    var leftSph by remember { mutableStateOf("") }
    var leftCyl by remember { mutableStateOf("") }
    var leftAxis by remember { mutableStateOf("") }
    var leftAdd by remember { mutableStateOf("") }

    var prescriptionDate by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var savedMessage by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        context.visionDataStore.data.collect { preferences ->
            rightSph = preferences[androidx.datastore.preferences.core.stringPreferencesKey("right_sph")] ?: ""
            rightCyl = preferences[androidx.datastore.preferences.core.stringPreferencesKey("right_cyl")] ?: ""
            rightAxis = preferences[androidx.datastore.preferences.core.stringPreferencesKey("right_axis")] ?: ""
            rightAdd = preferences[androidx.datastore.preferences.core.stringPreferencesKey("right_add")] ?: ""

            leftSph = preferences[androidx.datastore.preferences.core.stringPreferencesKey("left_sph")] ?: ""
            leftCyl = preferences[androidx.datastore.preferences.core.stringPreferencesKey("left_cyl")] ?: ""
            leftAxis = preferences[androidx.datastore.preferences.core.stringPreferencesKey("left_axis")] ?: ""
            leftAdd = preferences[androidx.datastore.preferences.core.stringPreferencesKey("left_add")] ?: ""

            prescriptionDate = preferences[androidx.datastore.preferences.core.stringPreferencesKey("prescription_date")] ?: ""
            notes = preferences[androidx.datastore.preferences.core.stringPreferencesKey("notes")] ?: ""
        }
    }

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

                HorizontalDivider(color = Panel)

                Text(
                    "Reading comfort",
                    color = Color.White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Card(
                    colors = CardDefaults.cardColors(containerColor = Panel)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("LIVE READING PREVIEW", color = Cyan)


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
            "Adjust settings to find your preferred reading experience.",
            color = Navy,
            fontSize = (textSize * 0.72f).sp,
            fontWeight = fontWeight
        )
    }
}


                        Text("Text size: ${textSize.toInt()} sp", color = SoftText)
                        Slider(
                            value = textSize,
                            onValueChange = { textSize = it },
                            valueRange = 16f..32f
                        )

                        Text("Preview zoom: ${"%.1f".format(zoom)}x", color = SoftText)
                        Slider(
                            value = zoom,
                            onValueChange = { zoom = it },
                            valueRange = 1f..2f
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Bold all preview text", color = Color.White)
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
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Text("RIGHT EYE", color = Cyan, fontWeight = FontWeight.Bold)
                ProfileField("SPH", rightSph) { rightSph = it }
                ProfileField("CYL", rightCyl) { rightCyl = it }
                ProfileField("AXIS", rightAxis) { rightAxis = it }
                ProfileField("ADD", rightAdd) { rightAdd = it }

                HorizontalDivider(color = Panel)

                Text("LEFT EYE", color = Cyan, fontWeight = FontWeight.Bold)
                ProfileField("SPH", leftSph) { leftSph = it }
                ProfileField("CYL", leftCyl) { leftCyl = it }
                ProfileField("AXIS", leftAxis) { leftAxis = it }
                ProfileField("ADD", leftAdd) { leftAdd = it }

                HorizontalDivider(color = Panel)

                ProfileField("Prescription date", prescriptionDate) {
                    prescriptionDate = it
                }

                ProfileField("Notes", notes) { notes = it }

                Button(
                    onClick = {
                        scope.launch {
                            context.visionDataStore.edit { preferences ->
                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("right_sph")] = rightSph
                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("right_cyl")] = rightCyl
                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("right_axis")] = rightAxis
                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("right_add")] = rightAdd

                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("left_sph")] = leftSph
                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("left_cyl")] = leftCyl
                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("left_axis")] = leftAxis
                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("left_add")] = leftAdd

                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("prescription_date")] = prescriptionDate
                                preferences[androidx.datastore.preferences.core.stringPreferencesKey("notes")] = notes
                            }
                            savedMessage = "Vision profile saved successfully"
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Cyan)
                ) {
                    Text("SAVE VISION PROFILE", color = Navy, fontWeight = FontWeight.Bold)
                }

                Text(savedMessage, color = Cyan)

                Text(
                    "Prototype 0.2.0 • Reading comfort only",
                    color = SoftText,
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
fun ProfileField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedBorderColor = Cyan,
            unfocusedBorderColor = SoftText,
            focusedLabelColor = Cyan,
            unfocusedLabelColor = SoftText
        )
    )
}
