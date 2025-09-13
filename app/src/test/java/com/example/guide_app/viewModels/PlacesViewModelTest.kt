package com.example.guide_app.viewModels

import com.example.guide_app.entities.Place
import com.example.guide_app.repositories.PlacesRepository
import com.example.guide_app.utils.PlaceType
import kotlinx.coroutines.flow.MutableStateFlow
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class FakePlacesRepository : PlacesRepository() {
    private val places = mutableMapOf<PlaceType, MutableStateFlow<List<Place>>>(
        PlaceType.RESTAURANT to MutableStateFlow(listOf(
            Place(id = 1, title = "Test Restaurant", description = "", imageResId = 1, type = PlaceType.RESTAURANT)
        ))
    )

    override fun getPlaces(type: PlaceType) = places[type]!!

    override fun getPlaceById(id: Int, type: PlaceType): Place? {
        return places[type]?.value?.find { it.id == id }
    }
}

class PlacesViewModelTest {
    private lateinit var viewModel: PlacesViewModel

    @Before
    fun setup() {
        viewModel = PlacesViewModel(FakePlacesRepository())
    }

    @Test
    fun `getPlaceById returns correct place`() {
        val place = viewModel.getPlaceById(1, PlaceType.RESTAURANT)
        assertNotNull(place)
        assertEquals("Test Restaurant", place?.title)
    }
}
