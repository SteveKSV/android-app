package com.example.guide_app.utils

enum class PlaceType(val id: Int) {
    ACCOMMODATION(1),
    RESTAURANT(2),
    ATTRACTION(3);

    companion object {
        // Функція для отримання PlaceType за ID
        fun fromId(id: Int): PlaceType? {
            return entries.find { it.id == id }
        }
    }
}

