package com.example.guide_app.data

import androidx.room.*
import com.example.guide_app.entities.Place

@Dao
interface PlaceDao {

    @Query("SELECT * FROM places")
    suspend fun getAll(): List<Place>

    @Query("SELECT * FROM places WHERE id = :placeId")
    suspend fun getById(placeId: Int): Place?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(places: List<Place>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(place: Place)

    @Delete
    suspend fun delete(place: Place)

    @Query("DELETE FROM places")
    suspend fun deleteAll()
}
