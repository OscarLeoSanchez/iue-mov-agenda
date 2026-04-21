package com.example.agendaap.util

import android.content.Context
import android.content.SharedPreferences

class PreferencesManager(context: Context) {

    private val prefs: SharedPreferences = context.getSharedPreferences(
        "preferencias_usuario",
        Context.MODE_PRIVATE
    )

    var nombreUsuario: String
        get() = prefs.getString(KEY_NOMBRE, "Estudiante") ?: "Estudiante"
        set(value) = prefs.edit().putString(KEY_NOMBRE, value).apply()

    var modoOscuro: Boolean
        get() = prefs.getBoolean(KEY_MODO_OSCURO, false)
        set(value) = prefs.edit().putBoolean(KEY_MODO_OSCURO, value).apply()

    var tutorialCompletado: Boolean
        get() = prefs.getBoolean(KEY_TUTORIAL, false)
        set(value) = prefs.edit().putBoolean(KEY_TUTORIAL, value).apply()

    companion object {
        private const val KEY_NOMBRE      = "nombre_usuario"
        private const val KEY_MODO_OSCURO = "modo_oscuro"
        private const val KEY_TUTORIAL    = "tutorial_completado"
    }
}