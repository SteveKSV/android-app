package com.example.guide_app.ui
import android.content.pm.ActivityInfo
import androidx.compose.ui.platform.LocalConfiguration
import com.example.guide_app.R
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.navigation.compose.rememberNavController
import androidx.test.ext.junit.rules.ActivityScenarioRule
import com.example.guide_app.MainActivity
import com.example.guide_app.entities.Place
import com.example.guide_app.screens.RestaurantsScreen
import com.example.guide_app.utils.PlaceType
import com.example.guide_app.viewModels.PlacesViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import org.junit.Rule
import org.junit.Test

// ✅ Фейковий ViewModel
class FakePlacesViewModel : PlacesViewModel() {

    private val _places = MutableStateFlow(
        listOf(
            Place(id = 1, title = "Cafe One", description = "Description", imageResId = R.drawable.hotel, type = PlaceType.RESTAURANT),
            Place(id = 2, title = "Cafe Two", description = "Description", imageResId = R.drawable.hotel, type = PlaceType.RESTAURANT),
            Place(id = 3, title = "Cafe Three", description = "Description", imageResId = R.drawable.hotel, type = PlaceType.RESTAURANT),
        )
    )

    override fun getPlaces(type: PlaceType): StateFlow<List<Place>> = _places
}

class RestaurantsScreenTest {

    // Функція для зміни розміру екрану
    private fun setScreenWidth(widthDp: Int) {
        composeTestRule.setContent {
            val configuration = LocalConfiguration.current
            configuration.screenWidthDp = widthDp
            RestaurantsScreen(navController = rememberNavController(), placesViewModel = FakePlacesViewModel())
        }
    }

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun restaurantsScreen_compactMode_displaysTopBarAndList() {
        composeTestRule.setContent {
            RestaurantsScreen(
                navController = rememberNavController(),
                placesViewModel = FakePlacesViewModel(),
            )
        }

        // Перевірка, що BottomBarNavigation присутній
        composeTestRule
            .onNodeWithTag("BottomNavigationBar")
            .assertExists()

        // Перевірка, що є список місць
        composeTestRule
            .onAllNodesWithTag("Card")
            .assertCountEquals(3)
    }

    // Тест для компактного екрану
    @Test
    fun test_adaptive_ui_on_compact_screen() {
        // Симулюємо компактний екран (screenWidthDp < 600)
        setScreenWidth(400)

        // Перевірка, чи відображається UI в компактному вигляді
        composeTestRule.onNodeWithTag("restaurants_screen").assertIsDisplayed()

        // Перевірка наявності компонентів для компактного екрану
        composeTestRule.onNodeWithTag("BottomNavigationBar").assertIsDisplayed()
    }

    // Тест для середнього екрану
    @Test
    fun test_adaptive_ui_on_medium_screen() {
        // Симулюємо середній екран (600 <= screenWidthDp < 840)
        setScreenWidth(700)

        // Перевірка, чи відображається UI в середньому вигляді
        composeTestRule.onNodeWithTag("restaurants_screen").assertIsDisplayed()

        // Перевірка наявності компонентів для середнього екрана
        composeTestRule.onNodeWithTag("NavigationRail").assertIsDisplayed()
    }

    // Тест для великого екрану
    @Test
    fun test_adaptive_ui_on_expanded_screen() {
        // Симулюємо великий екран (screenWidthDp >= 840)
        setScreenWidth(1000)

        // Перевірка, чи відображається UI у вигляді для великого екрана
        composeTestRule.onNodeWithTag("restaurants_screen").assertIsDisplayed()

        // Перевірка наявності компонентів для великого екрана
        composeTestRule.onNodeWithTag("NavigationRail").assertIsDisplayed()
    }

}
