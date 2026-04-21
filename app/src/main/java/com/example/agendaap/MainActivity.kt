package com.example.agendaap

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.agendaap.databinding.ActivityMainBinding
import com.example.agendaap.ui.TareasAdapter
import com.example.agendaap.ui.TareasViewModel
import com.example.agendaap.util.PreferencesManager
import com.example.agendaap.util.SessionManager
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TareasViewModel by viewModels()
    private lateinit var adapter: TareasAdapter
    private lateinit var prefs: PreferencesManager
    private lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = PreferencesManager(this)
        session = SessionManager(this)

        // Mostrar nombre guardado en SharedPreferences
        binding.tvBienvenida.text = "Hola, ${prefs.nombreUsuario}"

        // Simular que hay un token de sesión guardado
        if (session.authToken == null) {
            session.authToken = "token_demo_123"
        }

        configurarRecyclerView()
        configurarBoton()
        observarTareas()
    }

    private fun configurarRecyclerView() {
        adapter = TareasAdapter(
            onToggle = { tarea -> viewModel.toggleCompletada(tarea) },
            onEliminar = { tarea -> viewModel.eliminarTarea(tarea) }
        )
        binding.rvTareas.layoutManager = LinearLayoutManager(this)
        binding.rvTareas.adapter = adapter
    }

    private fun configurarBoton() {
        binding.btnAgregar.setOnClickListener {
            val titulo = binding.etNuevaTarea.text.toString()
            viewModel.agregarTarea(titulo)
            binding.etNuevaTarea.text.clear()
        }
    }

    private fun observarTareas() {
        lifecycleScope.launch {
            viewModel.todasLasTareas.collect { lista ->
                adapter.actualizarLista(lista)
            }
        }
    }
}