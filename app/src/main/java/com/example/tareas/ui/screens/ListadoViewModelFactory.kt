package com.example.tareas.ui.screens

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.tareas.data.TareasRepository
import com.example.tareas.data.local.DatabaseProvider
import com.example.tareas.data.remote.RetrofitClient

class ListadoViewModelFactory(private val context: Context): ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val dao = DatabaseProvider.getDatabase(context = context).tareasDao()
        val api = RetrofitClient.apiService

        val repository = TareasRepository(api, dao)

        return ListadoViewModel(repository = repository) as T
    }
}