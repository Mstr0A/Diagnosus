package com.a0.diagnosus

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import cafe.adriel.voyager.navigator.CurrentScreen
import cafe.adriel.voyager.navigator.Navigator
import com.a0.diagnosus.parts.A0TopBar
import com.a0.diagnosus.screens.MainScreen
import diagnosus.composeapp.generated.resources.Amogus
import diagnosus.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

@Composable
@Preview
fun App() {
    Navigator(MainScreen()) { navigator ->
        Scaffold(
            topBar = {
                A0TopBar(
                    title = "Diagnosus",
                    icon = painterResource(Res.drawable.Amogus),
                )
            },
        ) { innerPadding ->
            Box(
                modifier =
                    Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(Color(15, 23, 42)),
            ) {
                CurrentScreen()
            }
        }
    }
}
