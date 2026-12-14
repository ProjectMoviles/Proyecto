package com.example.appmedianoche

import android.app.Application
import com.example.appmedianoche.data.local.AppDatabase
import com.example.appmedianoche.data.local.DishRoomRepository
import com.example.appmedianoche.data.local.PlaceRoomRepository
import com.example.appmedianoche.data.local.VoteRoomRepository
import com.example.appmedianoche.domain.repository.IDishRepository
import com.example.appmedianoche.domain.repository.IPlaceRepository
import com.example.appmedianoche.domain.repository.IVoteRepository

class AntojitosApp : Application() {

    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }

    val dishRepository: IDishRepository by lazy { DishRoomRepository(database.dishDao()) }
    val placeRepository: IPlaceRepository by lazy { PlaceRoomRepository(database.placeDao()) }
    val voteRepository: IVoteRepository by lazy { VoteRoomRepository(database.voteDao()) }
}