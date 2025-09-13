// SettingsDataStore.kt
package com.example.guide_app.datastore

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.Flow

private val Context.dataStore by preferencesDataStore(name = "settings")

class SettingsDataStore(private val context: Context) {
    companion object {
        val NOTIFICATIONS_KEY = booleanPreferencesKey("notifications_enabled")
        val SOUND_KEY = booleanPreferencesKey("sound_enabled")
        val LANGUAGE_KEY = stringPreferencesKey("language")
    }

    val notificationsFlow: Flow<Boolean> = context.dataStore.data.map { it[NOTIFICATIONS_KEY] ?: true }
    val soundFlow: Flow<Boolean> = context.dataStore.data.map { it[SOUND_KEY] ?: true }
    val languageFlow: Flow<String> = context.dataStore.data.map { it[LANGUAGE_KEY] ?: "en" }

    suspend fun saveNotifications(enabled: Boolean) {
        context.dataStore.edit { it[NOTIFICATIONS_KEY] = enabled }
    }

    suspend fun saveSound(enabled: Boolean) {
        context.dataStore.edit { it[SOUND_KEY] = enabled }
    }

    suspend fun saveLanguage(lang: String) {
        context.dataStore.edit { it[LANGUAGE_KEY] = lang }
    }
}
