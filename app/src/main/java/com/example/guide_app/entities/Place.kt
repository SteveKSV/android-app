//package com.example.guide_app.entities
//
//import com.example.guide_app.utils.PlaceType
//import com.google.gson.annotations.SerializedName
//
//// Клас даних для представлення місця
//data class Place(
//    @SerializedName("Id") val id: Int,
//    @SerializedName("ImageUrl") val imageUrl: String,
//    @SerializedName("Title") val title: String,
//    @SerializedName("Description") val description: String,
//    @SerializedName("TypeId") val typeId: Int,  // Тип місця тепер числовий
//    @SerializedName("AverageRating") val averageRating: Float
//) {
//    // Перетворення TypeId на PlaceType
//    val type: PlaceType
//        get() = PlaceType.fromId(typeId) ?: PlaceType.ACCOMMODATION
//}

package com.example.guide_app.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import androidx.room.Ignore
import com.example.guide_app.utils.PlaceType

@Entity(tableName = "places")
data class Place(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Int,

    @ColumnInfo(name = "image_url")
    val imageUrl: String,

    @ColumnInfo(name = "title")
    val title: String,

    @ColumnInfo(name = "description")
    val description: String,

    @ColumnInfo(name = "type_id")
    val typeId: Int,

    @ColumnInfo(name = "average_rating")
    val averageRating: Float
) {
    @Ignore
    val type: PlaceType = PlaceType.fromId(typeId) ?: PlaceType.ACCOMMODATION
}