package com.example.guide_app.components

import android.app.Activity
import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

val LocalActivity = staticCompositionLocalOf<Activity?> { null }

@Composable
fun ProvideActivity(content: @Composable () -> Unit) {
    val context = LocalContext.current
    val activity = context as? Activity
    androidx.compose.runtime.CompositionLocalProvider(
        LocalActivity provides activity,
        content = content
    )
}