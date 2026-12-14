package com.example.appmedianoche.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

private const val SUMMARY_SELECT =
    "SELECT d.*, p.name AS placeName, p.latitude AS latitude, p.longitude AS longitude, " +
            "IFNULL(AVG(v.score), 0.0) AS averageScore, COUNT(v.id) AS voteCount " +
            "FROM dishes d " +
            "INNER JOIN places p ON p.id = d.placeId " +
            "LEFT JOIN votes v ON v.dishId = d.id"

@Dao
interface DishDao {

    @Query(SUMMARY_SELECT + " GROUP BY d.id ORDER BY d.createdAt DESC, d.name")
    fun getAllSummaries(): Flow<List<DishSummaryRow>>

    @Query(SUMMARY_SELECT +
            " WHERE d.id IN (SELECT dishId FROM votes) GROUP BY d.id ORDER BY d.name")
    fun getVotedSummaries(): Flow<List<DishSummaryRow>>

    @Query(SUMMARY_SELECT + " WHERE d.id = :id GROUP BY d.id")
    fun getSummaryById(id: String): Flow<DishSummaryRow?>

    @Query("SELECT * FROM dishes WHERE id = :id")
    suspend fun getDishById(id: String): DishEntity?

    @Insert
    suspend fun insertDish(dish: DishEntity)

    @Update
    suspend fun updateDish(dish: DishEntity)

    @Query("DELETE FROM dishes WHERE id = :id")
    suspend fun deleteDishById(id: String)
}