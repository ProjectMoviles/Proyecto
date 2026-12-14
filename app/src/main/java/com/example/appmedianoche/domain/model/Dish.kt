package com.example.appmedianoche.domain.model

import java.time.LocalDate

data class Dish(
    val id: String,
    val name: String,
    val placeId: String,
    val price: Int,
    val type: DishType,
    val rarityLevel: Int,          // 1..5
    val description: String,
    val photoPath: String?,        // absolute path of a file inside app internal storage
    val createdAt: LocalDate
)