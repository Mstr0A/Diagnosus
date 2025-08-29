package com.a0.diagnosus.parts

import androidx.compose.foundation.layout.*
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp

@Composable
fun A0TopBar(
    title: String,
    icon: Painter,
    actions: @Composable (RowScope.() -> Unit) = {},
) {
    TopAppBar(
        modifier = Modifier.fillMaxWidth(),
        backgroundColor = Color(15, 23, 42),
        elevation = 0.dp,
        title = {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = icon,
                    modifier = Modifier.size(90.dp).offset(x = (-20).dp),
                    contentDescription = "Amogus",
                )

                Text(text = title, color = Color.White, modifier = Modifier.offset(x = (-20).dp))
            }
        },
        actions = actions,
    )
}
