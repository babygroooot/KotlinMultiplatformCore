package com.ig.coremultiplatform

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.core.designsystem.LYTTheme

@Composable
fun App() = LYTTheme {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                color = Color.Blue
            )
            .systemBarsPadding()
    )
}

@Preview
@Composable
fun AppPreview() {
    App()
}
