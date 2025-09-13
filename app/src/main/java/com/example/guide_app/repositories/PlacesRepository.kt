package com.example.guide_app.repositories

import com.example.guide_app.api.RetrofitInstance
import com.example.guide_app.data.PlaceDao
import com.example.guide_app.entities.Place
import com.example.guide_app.utils.PlaceType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

open class PlacesRepository(private val placeDao: PlaceDao) {
    fun getPlaces(placeType: PlaceType? = null): Flow<List<Place>> = flow {
        val places = placeDao.getAll()
            val filteredPlaces = if (placeType != null) {
                places.filter { it.type == placeType }
            } else {
                places
            }
        emit(filteredPlaces)
    }

    suspend fun getPlaceById(id: Int): Place? {
        return placeDao.getById(id)
    }

    suspend fun addPlace(place: Place) {
        placeDao.insert(place)
    }

    suspend fun deletePlace(id: Int) {
        placeDao.getById(id)?.let { placeDao.delete(it) }
    }


    // Retrofit!!!!
//    private val placeApiService = RetrofitInstance.api
//
//    fun getPlaces(placeType: PlaceType? = null): Flow<List<Place>> = flow {
//        try {
//            // Fetch places from the API
//            val places = placeApiService.getPlaces()
//
//            // Apply filter if placeType is provided
//            val filteredPlaces = if (placeType != null) {
//                places.filter { it.type == placeType }
//            } else {
//                places
//            }
//
//            // Emit filtered or all places
//            emit(filteredPlaces)
//        } catch (e: HttpException) {
//            println("HTTP error: ${e.code()} ${e.message()}")
//            emit(emptyList())
//        } catch (e: IOException) {
//            println("Network error: ${e.localizedMessage}")
//            emit(emptyList())
//        } catch (e: Exception) {
//            println("Unexpected error: ${e.localizedMessage}")
//            emit(emptyList())
//        }
//    }
//
//    suspend fun getPlaceById(id: Int): Place? {
//        return try {
//            placeApiService.getPlaceById(id)
//        } catch (e: HttpException) {
//            println("HTTP error while fetching place by ID: ${e.code()} ${e.message()}")
//            null
//        } catch (e: IOException) {
//            println("Network error while fetching place: ${e.localizedMessage}")
//            null
//        } catch (e: Exception) {
//            println("Unexpected error while fetching place: ${e.localizedMessage}")
//            null
//        }
//    }
//
//    suspend fun addPlace(place: Place) {
//        try {
//            placeApiService.addPlace(place)
//            println("Place added successfully")
//        } catch (e: HttpException) {
//            println("HTTP error while adding place: ${e.code()} ${e.message()}")
//        } catch (e: IOException) {
//            println("Network error while adding place: ${e.localizedMessage}")
//        } catch (e: Exception) {
//            println("Unexpected error while adding place: ${e.localizedMessage}")
//        }
//    }
//
//
//    suspend fun deletePlace(id: Int) {
//        try {
//            placeApiService.deletePlace(id)
//            println("Place deleted successfully")
//        } catch (e: HttpException) {
//            println("HTTP error while deleting place: ${e.code()} ${e.message()}")
//        } catch (e: IOException) {
//            println("Network error while deleting place: ${e.localizedMessage}")
//        } catch (e: Exception) {
//            println("Unexpected error while deleting place: ${e.localizedMessage}")
//        }
//    }

}
