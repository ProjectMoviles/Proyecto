package com.example.appmedianoche.data.local

import com.example.appmedianoche.domain.model.Dish
import com.example.appmedianoche.domain.model.DishSummary
import com.example.appmedianoche.domain.repository.IDishRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DishRoomRepository(private val dishDao: DishDao) : IDishRepository {

    override fun getDishSummaries(): Flow<List<DishSummary>> =
        dishDao.getAllSummaries().map { rows -> rows.map { it.toSummary() } }

    override fun getVotedDishSummaries(): Flow<List<DishSummary>> =
        dishDao.getVotedSummaries().map { rows -> rows.map { it.toSummary() } }

    override fun getDishSummary(id: String): Flow<DishSummary?> =
        dishDao.getSummaryById(id.trim()).map { it?.toSummary() }

    override suspend fun getById(id: String): Dish? =
        dishDao.getDishById(id.trim())?.toDish()

    override suspend fun addDish(dish: Dish) = dishDao.insertDish(dish.toEntity())

    override suspend fun updateDish(dish: Dish) = dishDao.updateDish(dish.toEntity())

    override suspend fun deleteDish(id: String) = dishDao.deleteDishById(id.trim())
}