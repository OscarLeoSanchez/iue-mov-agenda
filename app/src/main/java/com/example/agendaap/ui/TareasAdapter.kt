package com.example.agendaap.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.agendaap.R
import com.example.agendaap.data.Tarea

class TareasAdapter(
    private val onToggle: (Tarea) -> Unit,
    private val onEliminar: (Tarea) -> Unit
) : RecyclerView.Adapter<TareasAdapter.TareaViewHolder>() {

    private var tareas: List<Tarea> = emptyList()

    fun actualizarLista(nuevaLista: List<Tarea>) {
        tareas = nuevaLista
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TareaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarea, parent, false)
        return TareaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TareaViewHolder, position: Int) {
        holder.bind(tareas[position])
    }

    override fun getItemCount() = tareas.size

    inner class TareaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val cbCompletada: CheckBox = itemView.findViewById(R.id.cbCompletada)
        private val tvTitulo: TextView = itemView.findViewById(R.id.tvTituloTarea)

        fun bind(tarea: Tarea) {
            tvTitulo.text = tarea.titulo
            cbCompletada.isChecked = tarea.completada

            cbCompletada.setOnClickListener { onToggle(tarea) }
            itemView.setOnLongClickListener {
                onEliminar(tarea)
                true
            }
        }
    }
}