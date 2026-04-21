package com.example.agendaap.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.agendaap.data.AppDatabase
import com.example.agendaap.data.Tarea
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class TareasViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).tareaDao()

    val todasLasTareas: Flow<List<Tarea>> = dao.obtenerTodas()

    fun agregarTarea(titulo: String) {
        if (titulo.isBlank()) return
        viewModelScope.launch(Dispatchers.IO) {
            dao.insertar(Tarea(titulo = titulo))
        }
    }

    fun toggleCompletada(tarea: Tarea) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.actualizar(tarea.copy(completada = !tarea.completada))
        }
    }

    fun eliminarTarea(tarea: Tarea) {
        viewModelScope.launch(Dispatchers.IO) {
            dao.eliminar(tarea)
        }
    }
}