package com.a0.diagnosus.parts

import diagnosus.composeapp.generated.resources.Res
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

fun checkPython(): Boolean =
    try {
        ProcessBuilder(listOf("python", "--version"))
            .redirectOutput(ProcessBuilder.Redirect.DISCARD)
            .redirectError(ProcessBuilder.Redirect.DISCARD)
            .start()
            .waitFor() == 0
    } catch (e: Exception) {
        false
    }

suspend fun runPythonScript(scriptPath: String): Int =
    withContext(Dispatchers.IO) {
        val scriptBytes = Res.readBytes(scriptPath)
        val tempFile = File.createTempFile("script_", ".py")
        tempFile.deleteOnExit()
        tempFile.writeBytes(scriptBytes)

        ProcessBuilder(listOf("python", tempFile.absolutePath))
            .redirectOutput(ProcessBuilder.Redirect.DISCARD)
            .redirectError(ProcessBuilder.Redirect.DISCARD)
            .start()
            .waitFor()
    }
