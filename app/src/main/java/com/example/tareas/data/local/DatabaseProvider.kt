package com.example.tareas.data.local

import android.content.Context
import androidx.room.Room

object DatabaseProvider {
    private var Instance: TareasDatabase? = null

    fun getDatabase(context: Context): TareasDatabase {
        // if the Instance is not null, return it, otherwise create a new database instance.
        return Instance ?: synchronized(this) {
            Room.databaseBuilder(
                context,
                TareasDatabase::class.java,
                "tareas_database"
            )
                .build()
                .also { Instance = it }
        }
    }
}