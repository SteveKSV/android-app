// SettingsViewModel.kt
package com.example.guide_app.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.guide_app.datastore.SettingsDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModelFactory(
    private val settingsDataStore: SettingsDataStore
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SettingsViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SettingsViewModel(settingsDataStore) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class SettingsViewModel(private val dataStore: SettingsDataStore) : ViewModel() {

    val notifications = dataStore.notificationsFlow.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        true
    )

    val sound = dataStore.soundFlow.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        true
    )

    val language = dataStore.languageFlow.stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        "en"
    )

    fun setNotifications(enabled: Boolean) {
        viewModelScope.launch { dataStore.saveNotifications(enabled) }
    }

    fun setSound(enabled: Boolean) {
        viewModelScope.launch { dataStore.saveSound(enabled) }
    }

    fun setLanguage(lang: String) {
        viewModelScope.launch { dataStore.saveLanguage(lang) }
    }
}
