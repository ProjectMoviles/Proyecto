package com.example.appmedianoche.domain.model

data class DishSummary(
    val dish: Dish,
    val place: Place,
    val averageScore: Double,
    val voteCount: Int
)