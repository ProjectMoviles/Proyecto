package com.example.appmedianoche.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.appmedianoche.domain.model.Dish
import com.example.appmedianoche.domain.model.DishType
import java.time.LocalDate

@Entity(
    tableName = "dishes",
    foreignKeys = [
        ForeignKey(
            entity = PlaceEntity::class,
            parentColumns = ["id"],
            childColumns = ["placeId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index("placeId")]
)
data class DishEntity(
    @PrimaryKey val id: String,
    val name: String,
    val placeId: String,
    val price: Int,
    val type: DishType,
    val rarityLevel: Int,
    val description: String,
    val photoPath: String?,
    val createdAt: LocalDate
)

fun DishEntity.toDish(): Dish = Dish(
    id = id,
    name = name,
    placeId = placeId,
    price = price,
    type = type,
    rarityLevel = rarityLevel,
    description = description,
    photoPath = photoPath,
    createdAt = createdAt
)

fun Dish.toEntity(): DishEntity = DishEntity(
    id = id,
    name = name,
    placeId = placeId,
    price = price,
    type = type,
    rarityLevel = rarityLevel,
    description = description,
    photoPath = photoPath,
    createdAt = createdAt
)