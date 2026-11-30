package com.example.tareas.data.remote

import retrofit2.http.GET
import retrofit2.http.Path

interface TareasApiService {

    @GET("todos")
    suspend fun obtenerTareas(): List<TareaDto>

    @GET("todos/{id}")
    suspend fun obtenerTarea(@Path("id") id: Int): TareaDto
}