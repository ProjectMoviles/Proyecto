package com.example.appmedianoche.domain.repository

import com.example.appmedianoche.domain.model.Dish
import com.example.appmedianoche.domain.model.DishSummary
import kotlinx.coroutines.flow.Flow

interface IDishRepository {
    fun getDishSummaries(): Flow<List<DishSummary>>
    fun getVotedDishSummaries(): Flow<List<DishSummary>>
    fun getDishSummary(id: String): Flow<DishSummary?>
    suspend fun getById(id: String): Dish?
    suspend fun addDish(dish: Dish)
    suspend fun updateDish(dish: Dish)
    suspend fun deleteDish(id: String)
}