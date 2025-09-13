package com.example.guide_app

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.guide_app.components.LocalizedApp
import com.example.guide_app.components.ProvideActivity
import com.example.guide_app.data.AppDatabase
import com.example.guide_app.datastore.SettingsDataStore
import com.example.guide_app.repositories.PlacesRepository
import com.example.guide_app.ui.theme.GuideAppTheme
import com.example.guide_app.utils.LocaleUtils
import com.example.guide_app.viewModels.PlacesViewModel
import com.example.guide_app.viewModels.PlacesViewModelFactory
import com.example.guide_app.viewModels.SettingsViewModel
import com.example.guide_app.viewModels.SettingsViewModelFactory
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking


import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.guide_app.utils.PlaceAdapter

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
class MainActivity : AppCompatActivity() {

    private lateinit var settingsViewModel: SettingsViewModel
    private lateinit var placesViewModel: PlacesViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LifecycleLog", "MainActivity: onCreate")

        val db = AppDatabase.getInstance(applicationContext)
        val placesRepository = PlacesRepository(db.placeDao())
        placesViewModel = ViewModelProvider(
            this,
            PlacesViewModelFactory(placesRepository)
        )[PlacesViewModel::class.java]

        val settingsDataStore = SettingsDataStore(applicationContext)
        settingsViewModel = ViewModelProvider(
            this,
            SettingsViewModelFactory(settingsDataStore)
        )[SettingsViewModel::class.java]

        val savedLanguage = runBlocking {
            settingsDataStore.languageFlow.first()
        }

        LocaleUtils.updateLocale(this, savedLanguage)

        installSplashScreen()

        setContent {
            GuideAppTheme {
                ProvideActivity {
                    val language by settingsViewModel.language.collectAsState()
                    LocalizedApp(language = language) {
                        AppNavigation(placesViewModel = placesViewModel)
                    }
                }
            }
        }
    }

    // Logs
    override fun onStart() {
        super.onStart()
        Log.d("LifecycleLog", "MainActivity: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LifecycleLog", "MainActivity: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LifecycleLog", "MainActivity: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LifecycleLog", "MainActivity: onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LifecycleLog", "MainActivity: onDestroy")
    }
}

class AboutActivity : AppCompatActivity() {

    override fun attachBaseContext(newBase: Context) {
        val language = runBlocking {
            SettingsDataStore(newBase).languageFlow.first()
        }
        val context = LocaleUtils.updateLocale(newBase, language)
        super.attachBaseContext(context)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        findViewById<Button>(R.id.about_back_button).setOnClickListener {
            finish()
        }
    }
}

class PlaceListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        recyclerView = findViewById(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Отримання з БД
        val db = AppDatabase.getInstance(applicationContext)
        val placeDao = db.placeDao()

        CoroutineScope(Dispatchers.Main).launch {
            val places = placeDao.getAll()
            recyclerView.adapter = PlaceAdapter(places)
        }
    }
}
