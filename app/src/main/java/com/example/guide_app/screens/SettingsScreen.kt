package com.example.guide_app.screens

import android.app.Activity
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.guide_app.R
import com.example.guide_app.components.BottomBarNavigation
import com.example.guide_app.components.LocalActivity
import com.example.guide_app.components.SideNavigationRail
import com.example.guide_app.components.TopBar
import com.example.guide_app.datastore.SettingsDataStore
import com.example.guide_app.utils.ScreenType
import com.example.guide_app.utils.getScreenType
import com.example.guide_app.viewModels.SettingsViewModel
import com.example.guide_app.viewModels.SettingsViewModelFactory

@Composable
fun SettingsScreen(navController: NavController) {
    val context = LocalContext.current
    val settingsDataStore = remember { SettingsDataStore(context) }
    val viewModel: SettingsViewModel = viewModel(factory = SettingsViewModelFactory(settingsDataStore))

    val screenType = getScreenType()

    val notifications by viewModel.notifications.collectAsState()
    val sound by viewModel.sound.collectAsState()
    val language by viewModel.language.collectAsState()
    val langOptions = listOf("uk", "en")

    val content: @Composable ColumnScope.() -> Unit = {
        SettingItem(stringResource(R.string.settings_notification), notifications) { viewModel.setNotifications(it) }
        SettingItem(stringResource(R.string.settings_sound), sound) { viewModel.setSound(it) }
        LanguageDropdown(language, langOptions) { viewModel.setLanguage(it) }
    }

    when (screenType) {
        ScreenType.COMPACT -> {
            Scaffold(
                topBar = { TopBar(title = stringResource(R.string.settings_topBar), navController = navController) },
                bottomBar = { BottomBarNavigation(navController) },
                containerColor = MaterialTheme.colorScheme.background
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp)
                ) {
                    content()
                }
            }
        }
        else -> {
            Scaffold(
                topBar = { TopBar(title = stringResource(R.string.settings_topBar), navController = navController) },
                containerColor = MaterialTheme.colorScheme.background
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            top = innerPadding.calculateTopPadding(),
                            start = innerPadding.calculateStartPadding(LayoutDirection.Ltr),
                            end = innerPadding.calculateEndPadding(LayoutDirection.Ltr)
                            // без знизу падінгу
                        )
                ) {
                    SideNavigationRail(navController = navController) {
                        Column(
                            modifier = Modifier.padding(
                                top = innerPadding.calculateTopPadding(),
                                start = innerPadding.calculateStartPadding(LayoutDirection.Ltr),
                                end = innerPadding.calculateEndPadding(LayoutDirection.Ltr)
                                // без знизу падінгу
                            )
                        ) {
                            content()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingItem(label: String, value: Boolean, onToggle: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label)
        Switch(checked = value, onCheckedChange = onToggle)
    }
}

@Composable
fun LanguageDropdown(currentLang: String, options: List<String>, onSelect: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }
    val activity = LocalActivity.current
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(text = stringResource(R.string.settings_language))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
                .padding(vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = currentLang)
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Вибрати мову"
                )
            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.fillMaxWidth()
            ) {
                options.forEach { lang ->
                    DropdownMenuItem(
                        text = { Text(lang) },
                        onClick = {
                            onSelect(lang)
                            expanded = false
                            activity?.recreate()
                        }
                    )
                }
            }
        }
    }
}
