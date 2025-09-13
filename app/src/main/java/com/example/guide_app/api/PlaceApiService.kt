package com.example.guide_app.api

import com.example.guide_app.entities.Place
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface PlaceApiService {
    @GET("/places")
    suspend fun getPlaces(): List<Place>

    @GET("/places/{id}")
    suspend fun getPlaceById(@Path("id") id: Int): Place

    @POST("/places")
    suspend fun addPlace(@Body place: Place)

    @DELETE("/places/{id}")
    suspend fun deletePlace(@Path("id") placeId: Int)
}
