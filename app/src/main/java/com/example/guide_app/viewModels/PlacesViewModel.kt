package com.example.guide_app.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.guide_app.entities.Place
import com.example.guide_app.repositories.PlacesRepository
import com.example.guide_app.utils.PlaceType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PlacesViewModel(private val repository: PlacesRepository) : ViewModel()
{
    // Список місць
    private val _places = MutableStateFlow<List<Place>>(emptyList())
    val places: StateFlow<List<Place>> = _places

    // Одне місце за ID
    private val _selectedPlace = MutableStateFlow<Place?>(null)
    val selectedPlace: StateFlow<Place?> = _selectedPlace

    // Завантаження списку місць
    fun getPlaces(placeType: PlaceType) {
        viewModelScope.launch {
            repository.getPlaces(placeType)
                .collect { placesList ->
                    _places.value = placesList
                }
        }
    }

    // Завантаження одного місця по ID
    fun getPlaceById(id: Int) {
        viewModelScope.launch {
            try {
                // Fetch the place from the repository
                val place = repository.getPlaceById(id)
                // Update the state with the fetched place
                _selectedPlace.value = place
            } catch (e: Exception) {
                println("Error: ${e.message}")
                _selectedPlace.value = null
            }
        }
    }

    // Додавання нового місця
    fun addPlace(place: Place, placeType: PlaceType) {
        viewModelScope.launch {
            repository.addPlace(place)
            // Завантажити оновлений список після додавання
            getPlaces(placeType)
        }
    }

    // Видалення місця
    fun deletePlace(placeId: Int, placeType: PlaceType) {
        viewModelScope.launch {
            repository.deletePlace(placeId)
            // Завантажити оновлений список після видалення
            getPlaces(placeType)
        }
    }
}

class PlacesViewModelFactory(private val repository: PlacesRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PlacesViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PlacesViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
