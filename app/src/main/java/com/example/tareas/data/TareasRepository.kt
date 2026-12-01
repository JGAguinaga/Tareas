package com.example.tareas.data

import com.example.tareas.data.local.TareaEntity
import com.example.tareas.data.local.TareasDao
import com.example.tareas.data.remote.RetrofitClient
import com.example.tareas.data.remote.TareaDto
import com.example.tareas.data.remote.TareasApiService
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow

class TareasRepository(
    private val apiService: TareasApiService,
    private val tareasDao: TareasDao
) {
    /*suspend fun obtenerTareas(): List<TareaDto>{
        return apiService.obtenerTareas()
    }*/

    val tareasLocales = tareasDao.observarTareas()

    suspend fun sincronizarTareas(): Result<Unit>{
        return try {
            val tareasRemotas = apiService.obtenerTareas()
            val tareasMapeadas = tareasRemotas.map { t ->
                TareaEntity(userId = t.userId, id = t.id, title = t.title, completed = t.completed)
            }
            tareasDao.insertarTareas(tareasMapeadas)
            Result.success(Unit)
        }
        catch (e: CancellationException){
            throw e
        }
        catch (e: Exception){
            Result.failure(e)
        }
    }
}