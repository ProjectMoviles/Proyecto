package com.example.appmedianoche.data.local

import androidx.room.Dao
import androidx.room.Insert

@Dao
interface VoteDao {
    @Insert
    suspend fun insertVote(vote: VoteEntity)
}