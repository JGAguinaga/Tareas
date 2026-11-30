package com.example.tareas.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tareas.data.remote.TareaDto
import com.example.tareas.data.TareasRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ListadoUiState(
    val cargando: Boolean = false,
    val mensaje: String = "Iniciando...",
    val tareas: List<TareaDto> = emptyList()
)

class ListadoViewModel: ViewModel() {
    private val _uiState = MutableStateFlow(ListadoUiState())
    val uiState = _uiState.asStateFlow()

    val repository = TareasRepository()

    init {
        cargarDatos()
    }

    var corrutina: Job? = null

    fun cargarDatos(){
        corrutina = viewModelScope.launch {

            try {
                _uiState.update { it.copy(cargando = true, mensaje = "Cargando datos", tareas = emptyList()) }
                val listaTareas = repository.obtenerTareas()
                _uiState.update { it.copy(cargando = false, mensaje = "Datos cargados!", tareas = listaTareas) }
            }
            catch (e: CancellationException){
                _uiState.update { it.copy(cargando = false, mensaje = "Cancelado") }
            }
        }
    }

    fun cancelar(){
        corrutina?.cancel()
    }
}