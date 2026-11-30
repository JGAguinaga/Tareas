package com.example.tareas.data

import com.example.tareas.data.remote.RetrofitClient
import com.example.tareas.data.remote.TareaDto
import com.example.tareas.data.remote.TareasApiService

class TareasRepository(private val apiService: TareasApiService = RetrofitClient.apiService) {
    suspend fun obtenerTareas(): List<TareaDto>{
        return apiService.obtenerTareas()
    }
}