package com.example.appmedianoche.data.local

import androidx.room.TypeConverter
import com.example.appmedianoche.domain.model.DishType
import java.time.LocalDate

class Converters {
    @TypeConverter
    fun fromLocalDate(value: LocalDate?): String? = value?.toString()

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? = value?.let { LocalDate.parse(it) }

    @TypeConverter
    fun fromDishType(value: DishType?): String? = value?.name

    @TypeConverter
    fun toDishType(value: String?): DishType? = value?.let { DishType.valueOf(it) }
}