package com.example.guide_app.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

enum class ScreenType { COMPACT, MEDIUM, EXPANDED }

@Composable
fun getScreenType(): ScreenType {
    val configuration = LocalConfiguration.current
    val screenWidth = configuration.screenWidthDp

    return when {
        screenWidth < 600 -> ScreenType.COMPACT
        screenWidth < 840 -> ScreenType.MEDIUM
        else -> ScreenType.EXPANDED
    }
}
