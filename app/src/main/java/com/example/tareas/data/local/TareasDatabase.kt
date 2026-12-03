package com.example.tareas.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TareaEntity::class, Usuario::class], version = 1)
abstract class TareasDatabase: RoomDatabase() {
    abstract fun tareasDao(): TareasDao
}