package com.example.guide_app.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.example.guide_app.utils.LocaleUtils
import androidx.compose.runtime.staticCompositionLocalOf
import com.example.guide_app.utils.LocaleUtils.LocalAppContext

@Composable
fun LocalizedApp(language: String, content: @Composable () -> Unit) {
    val baseContext = LocalContext.current
    val localizedContext = remember(language) {
        LocaleUtils.updateLocale(baseContext, language)
    }

    CompositionLocalProvider(
        LocalAppContext provides localizedContext,
        LocalContext provides localizedContext
    ) {
        content()
    }
}

