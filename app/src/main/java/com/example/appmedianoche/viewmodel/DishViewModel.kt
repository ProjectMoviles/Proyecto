package com.example.appmedianoche.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.appmedianoche.AntojitosApp
import com.example.appmedianoche.domain.model.Dish
import com.example.appmedianoche.domain.model.DishSummary
import com.example.appmedianoche.domain.model.DishType
import com.example.appmedianoche.domain.model.Place
import com.example.appmedianoche.domain.repository.IDishRepository
import com.example.appmedianoche.domain.repository.IPlaceRepository
import com.example.appmedianoche.util.Util
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class DishViewModel(application: Application) : AndroidViewModel(application) {

    private val dishRepository: IDishRepository =
        (application as AntojitosApp).dishRepository
    private val placeRepository: IPlaceRepository =
        (application as AntojitosApp).placeRepository

    val dishes: StateFlow<List<DishSummary>> = dishRepository.getDishSummaries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val votedDishes: StateFlow<List<DishSummary>> = dishRepository.getVotedDishSummaries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun observeDish(id: String): Flow<DishSummary?> = dishRepository.getDishSummary(id)

    suspend fun getDishById(id: String): Dish? = dishRepository.getById(id)

    suspend fun getPlaceById(id: String): Place? = placeRepository.getById(id)

    fun saveDish(
        dish: Dish,
        placeName: String,
        latitude: Double?,
        longitude: Double?,
        isEdit: Boolean,
        onComplete: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val existing = placeRepository.findByName(placeName)
                val place = if (existing != null) {
                    val updated = existing.copy(
                        latitude = latitude ?: existing.latitude,
                        longitude = longitude ?: existing.longitude
                    )
                    if (updated != existing) placeRepository.updatePlace(updated)
                    updated
                } else {
                    val created = Place(Util.newId(), placeName.trim(), latitude, longitude)
                    placeRepository.addPlace(created)
                    created
                }
                val toSave = dish.copy(placeId = place.id)
                if (isEdit) dishRepository.updateDish(toSave) else dishRepository.addDish(toSave)
                onComplete()
            } catch (e: Exception) {
                onError(e.message ?: "Unexpected error")
            }
        }
    }

    fun removeDish(id: String, onComplete: () -> Unit) {
        viewModelScope.launch {
            dishRepository.deleteDish(id)
            onComplete()
        }
    }

    fun filterDishes(
        source: List<DishSummary>,
        query: String = "",
        minRarity: Int = 1,
        maxPrice: Int? = null,
        type: DishType? = null,
        minScore: Double = 0.0
    ): List<DishSummary> {
        return source.filter { item ->
            (item.dish.name.contains(query, ignoreCase = true) ||
                    item.place.name.contains(query, ignoreCase = true)) &&
                    item.dish.rarityLevel >= minRarity &&
                    (maxPrice == null || item.dish.price <= maxPrice) &&
                    (type == null || item.dish.type == type) &&
                    item.averageScore >= minScore
        }
    }

    class Factory(private val application: Application) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(DishViewModel::class.java)) {
                return DishViewModel(application) as T
            } else {
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    }
}