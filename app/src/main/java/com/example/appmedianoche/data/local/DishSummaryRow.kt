package com.example.appmedianoche.data.local

import androidx.room.Embedded
import com.example.appmedianoche.domain.model.DishSummary
import com.example.appmedianoche.domain.model.Place

data class DishSummaryRow(
    @Embedded val dish: DishEntity,
    val placeName: String,
    val latitude: Double?,
    val longitude: Double?,
    val averageScore: Double,
    val voteCount: Int
)

fun DishSummaryRow.toSummary(): DishSummary = DishSummary(
    dish = dish.toDish(),
    place = Place(dish.placeId, placeName, latitude, longitude),
    averageScore = averageScore,
    voteCount = voteCount
)