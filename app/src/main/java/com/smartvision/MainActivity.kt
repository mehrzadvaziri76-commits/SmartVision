cat > app/src/main/java/com/smartvision/MainActivity.kt <<'EOF'
package com.smartvision

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import kotlinx.coroutines.launch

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
fun ProfileField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    numeric: Boolean = true
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (numeric) KeyboardType.Decimal
                           else KeyboardType.Text
        ),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Cyan,
            focusedLabelColor = Cyan,
            cursorColor = Cyan,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        )
    )
}

@Composable
fun EyeSection(
    title: String,
    sph: String,
    onSph: (String) -> Unit,
    cyl: String,
    onCyl: (String) -> Unit,
    axis: String,
    onAxis: (String) -> Unit,
    add: String,
    onAdd: (String) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                title,
                color = Cyan,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )
            ProfileField("SPH", sph, onSph)
            ProfileField("CYL", cyl, onCyl)
            ProfileField("AXIS (0–180)", axis, onAxis)
            ProfileField("ADD", add, onAdd)
        }
    }
}

@Composable
fun SmartVisionApp() {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val savedProfile by context.readVisionProfile()
        .collectAsState(initial = VisionProfile())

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
    var saveMessage by remember { mutableStateOf("") }

    LaunchedEffect(savedProfile) {
        rightSph = savedProfile.rightSph
        rightCyl = savedProfile.rightCyl
        rightAxis = savedProfile.rightAxis
        rightAdd = savedProfile.rightAdd

        leftSph = savedProfile.leftSph
        leftCyl = savedProfile.leftCyl
        leftAxis = savedProfile.leftAxis
        leftAdd = savedProfile.leftAdd

        prescriptionDate = savedProfile.prescriptionDate
        notes = savedProfile.notes
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Cyan,
            background = Navy,
            surface = Panel
        )
    ) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Navy
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Column {
                    Text(
                        "SMART VISION",
                        color = Cyan,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "PERSONAL VISION PROFILE",
                        color = SoftText,
                        fontSize = 11.sp,
                        letterSpacing = 2.sp
                    )
                }

                HorizontalDivider(color = Panel)

                Text(
                    "Vision prescription",
                    color = Color.White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Enter the values exactly as written on your prescription.",
                    color = SoftText,
                    fontSize = 13.sp
                )

                EyeSection(
                    title = "Right eye (OD)",
                    sph = rightSph,
                    onSph = { rightSph = it },
                    cyl = rightCyl,
                    onCyl = { rightCyl = it },
                    axis = rightAxis,
                    onAxis = { rightAxis = it },
                    add = rightAdd,
                    onAdd = { rightAdd = it }
                )

                EyeSection(
                    title = "Left eye (OS)",
                    sph = leftSph,
                    onSph = { leftSph = it },
                    cyl = leftCyl,
                    onCyl = { leftCyl = it },
                    axis = leftAxis,
                    onAxis = { leftAxis = it },
                    add = leftAdd,
                    onAdd = { leftAdd = it }
                )

                Text(
                    "Prescription details",
                    color = Cyan,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                ProfileField(
                    "Prescription date",
                    prescriptionDate,
                    { prescriptionDate = it },
                    numeric = false
                )

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes (optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Cyan,
                        focusedLabelColor = Cyan,
                        cursorColor = Cyan,
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White
                    )
                )

                Button(
                    onClick = {
                        val profile = VisionProfile(
                            rightSph, rightCyl, rightAxis, rightAdd,
                            leftSph, leftCyl, leftAxis, leftAdd,
                            prescriptionDate, notes
                        )
                        scope.launch {
                            try {
                                context.saveVisionProfile(profile)
                                saveMessage = "Vision profile saved successfully."
                            } catch (error: Exception) {
                                saveMessage = "Could not save profile."
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Cyan,
                        contentColor = Navy
                    )
                ) {
                    Text(
                        "SAVE VISION PROFILE",
                        fontWeight = FontWeight.Bold
                    )
                }

                if (saveMessage.isNotEmpty()) {
                    Text(saveMessage, color = Cyan)
                }

                Text(
                    "Stored locally on this device. This is not a medical test.",
                    color = SoftText,
                    fontSize = 11.sp
                )

                Spacer(Modifier.height(20.dp))
            }
        }
    }
}
EOF