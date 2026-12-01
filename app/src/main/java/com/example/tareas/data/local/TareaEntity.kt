package com.example.tareas.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tareas")
data class TareaEntity(
    val userId: Int,
    @PrimaryKey val id: Int,
    val title: String,
    val completed: Boolean
)
