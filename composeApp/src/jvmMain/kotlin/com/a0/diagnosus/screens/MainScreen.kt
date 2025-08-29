package com.a0.diagnosus.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import com.a0.diagnosus.parts.checkPython
import com.a0.diagnosus.parts.runPythonScript
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainScreen : Screen {
    @Composable
    override fun Content() {
        mainScreen()
    }
}

@Composable
fun mainScreen() {
    val scope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        var expanded by remember { mutableStateOf(false) }
        var pythonCheckComplete by remember { mutableStateOf(false) }
        var pythonAvailable by remember { mutableStateOf(false) }
        var errorMessage by remember { mutableStateOf<String?>(null) }

        val buttonOffset by animateDpAsState(if (expanded) (-30).dp else 0.dp)

        val scanItems =
            listOf(
                "Checking registry",
                "Analyzing processes",
                "Scanning ports",
                "Verifying system files",
                "Inspecting memory",
                "Checking network adapters",
                "Validating drivers",
                "Scanning installed programs",
            )

        var scanProgress by remember { mutableStateOf(List(scanItems.size) { "Pending" }) }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(
                onClick = {
                    scope.launch {
                        try {
                            // Check for Python first
                            pythonAvailable = checkPython()
                            pythonCheckComplete = true

                            if (pythonAvailable) {
                                expanded = true
                                // Run the Python script
                                val exitCode = runPythonScript("files/script.py")
                                if (exitCode != 0) {
                                    errorMessage = "Python script failed with exit code: $exitCode"
                                }
                            } else {
                                errorMessage = "Python is not installed on this system"
                            }
                        } catch (e: Exception) {
                            errorMessage = "Error: ${e.message}"
                            pythonCheckComplete = true
                        }
                    }
                },
                enabled = !expanded,
                modifier = Modifier.offset(y = buttonOffset),
                colors = ButtonDefaults.buttonColors(Color(22, 95, 236, 255)),
            ) {
                Text(
                    text =
                        when {
                            !pythonCheckComplete -> "Start Scan"
                            !pythonAvailable -> "Python Required"
                            expanded -> "Scanning in progress..."
                            else -> "Start Scan"
                        },
                    color = Color.White,
                )
            }

            // Show error message if any
            errorMessage?.let {
                Text(
                    text = it,
                    color = Color.Red,
                    modifier = Modifier.padding(8.dp),
                )
            }

            AnimatedVisibility(visible = expanded && pythonAvailable) {
                Surface(
                    color = Color.Transparent.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(8.dp),
                    elevation = 4.dp,
                ) {
                    Column(
                        horizontalAlignment = Alignment.Start,
                        modifier =
                            Modifier
                                .padding(16.dp)
                                .fillMaxWidth(0.5f),
                    ) {
                        LaunchedEffect(Unit) {
                            val totalDuration = 5 * 60 * 1000L
                            val randomDelays =
                                List(scanItems.size) { (500L..5000L).random() }.toMutableList()
                            val sum = randomDelays.sum()
                            val scale = totalDuration.toDouble() / sum

                            val adjustedDelays = randomDelays.map { (it * scale).toLong() }

                            scanItems.forEachIndexed { index, _ ->
                                scanProgress =
                                    scanProgress.toMutableList().apply {
                                        this[index] = "Scanning"
                                    }
                                delay(adjustedDelays[index])
                                scanProgress =
                                    scanProgress.toMutableList().apply {
                                        this[index] = "Done ✓"
                                    }
                            }
                        }

                        var dotCount by remember { mutableStateOf(0) }
                        LaunchedEffect(Unit) {
                            while (true) {
                                delay(500)
                                dotCount = (dotCount + 1) % 4
                            }
                        }

                        Text(
                            text = "System Scan in Progress" + ".".repeat(dotCount),
                            textAlign = TextAlign.Center,
                            color = Color.White,
                        )
                        Spacer(Modifier.height(12.dp))

                        scanItems.forEachIndexed { index, item ->
                            val state = scanProgress[index]
                            val displayText =
                                if (state.startsWith("Scanning")) {
                                    "$item: $state${".".repeat(dotCount)}"
                                } else {
                                    "$item: $state"
                                }

                            Text(
                                text = displayText,
                                textAlign = TextAlign.Center,
                                color = Color.White,
                                modifier = Modifier.padding(vertical = 4.dp),
                            )
                        }
                    }
                }
            }
        }
    }
}
