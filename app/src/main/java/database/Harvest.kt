package com.example.jenugumpu.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "harvest_table")
data class Harvest(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val location: String,

    val quantity: String,

    val floralSource: String
)