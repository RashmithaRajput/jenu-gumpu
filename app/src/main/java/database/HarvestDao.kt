package com.example.jenugumpu.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface HarvestDao {

    @Insert
    suspend fun insertHarvest(harvest: Harvest)

    @Query("SELECT * FROM harvest_table")
    suspend fun getAllHarvests(): List<Harvest>
}