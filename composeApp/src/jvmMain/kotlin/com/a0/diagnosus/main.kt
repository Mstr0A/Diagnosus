package com.a0.diagnosus

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() =
    application {
        Window(
            onCloseRequest = ::exitApplication,
            resizable = false,
            title = "Diagnosus",
        ) {
            App()
        }
    }
