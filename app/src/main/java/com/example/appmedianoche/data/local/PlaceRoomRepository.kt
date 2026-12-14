package com.example.appmedianoche.data.local

import com.example.appmedianoche.domain.model.Place
import com.example.appmedianoche.domain.repository.IPlaceRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PlaceRoomRepository(private val placeDao: PlaceDao) : IPlaceRepository {

    override fun getPlaces(): Flow<List<Place>> =
        placeDao.getAllPlaces().map { entities -> entities.map { it.toPlace() } }

    override suspend fun getById(id: String): Place? =
        placeDao.getPlaceById(id.trim())?.toPlace()

    override suspend fun findByName(name: String): Place? =
        placeDao.findPlaceByName(name.trim())?.toPlace()

    override suspend fun addPlace(place: Place) = placeDao.insertPlace(place.toEntity())

    override suspend fun updatePlace(place: Place) = placeDao.updatePlace(place.toEntity())
}