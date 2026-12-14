package com.example.appmedianoche.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.appmedianoche.domain.model.Place

@Entity(tableName = "places")
data class PlaceEntity(
    @PrimaryKey val id: String,
    val name: String,
    val latitude: Double?,
    val longitude: Double?
)

fun PlaceEntity.toPlace(): Place = Place(id, name, latitude, longitude)

fun Place.toEntity(): PlaceEntity = PlaceEntity(id, name, latitude, longitude)