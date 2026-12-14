package com.example.appmedianoche.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.appmedianoche.domain.model.Vote

// Votes are deleted automatically when their dish is deleted (CASCADE).
@Entity(
    tableName = "votes",
    foreignKeys = [
        ForeignKey(
            entity = DishEntity::class,
            parentColumns = ["id"],
            childColumns = ["dishId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("dishId")]
)
data class VoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dishId: String,
    val score: Int,
    val recommends: Boolean
)

fun VoteEntity.toVote(): Vote = Vote(id, dishId, score, recommends)

fun Vote.toEntity(): VoteEntity = VoteEntity(id, dishId, score, recommends)