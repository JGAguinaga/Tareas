package com.example.tareas.data.local

import androidx.room.Entity

@Entity
data class TareaEntity(
    val userId: Int,
    val id: Int,
    val title: String,
    val completed: Boolean
)
