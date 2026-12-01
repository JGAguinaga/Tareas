package com.example.tareas.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tareas.data.remote.TareaDto
import com.example.tareas.data.TareasRepository
import com.example.tareas.data.local.TareaEntity
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ListadoUiState(
    val cargando: Boolean = false,
    val mensaje: String = "Iniciando...",
    val tareas: List<TareaEntity> = emptyList()
)

class ListadoViewModel(private val repository: TareasRepository): ViewModel() {
    private val _uiState = MutableStateFlow(ListadoUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.tareasLocales.collect { tareasLocales ->
                _uiState.update({ it.copy(tareas = tareasLocales) })
            }
        }
    }

    var corrutina: Job? = null

    fun cargarDatos(){
        corrutina = viewModelScope.launch {
            _uiState.update { it.copy(cargando = true, mensaje = "Sincronizando datos", tareas = emptyList()) }
            try {
                repository.sincronizarTareas()
                    .onSuccess {
                        _uiState.update { it.copy(cargando = false, mensaje = "Sincronización completa") }
                    }
                    .onFailure {
                        _uiState.update { it.copy(cargando = false, mensaje = "Sin conexión. Mostrando datos locales.") }
                    }
            }
            catch (e: CancellationException){
                _uiState.update { it.copy(cargando = false, mensaje = "Sincronización cancelada") }
            }
        }
    }

    fun cancelar(){
        corrutina?.cancel()
    }
}