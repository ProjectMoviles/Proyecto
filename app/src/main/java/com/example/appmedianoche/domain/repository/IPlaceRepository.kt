package com.example.appmedianoche.domain.repository

import com.example.appmedianoche.domain.model.Place
import kotlinx.coroutines.flow.Flow

interface IPlaceRepository {
    fun getPlaces(): Flow<List<Place>>
    suspend fun getById(id: String): Place?
    suspend fun findByName(name: String): Place?
    suspend fun addPlace(place: Place)
    suspend fun updatePlace(place: Place)
}