package com.example.tabs.storage

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "user_prefs")

class UserDataStore(private val context: Context) {

    // Las claves
    companion object {
        val NOMBRE_KEY = stringPreferencesKey("nombre")
        val CORREO_KEY = stringPreferencesKey("correo")
        val EDAD_KEY = stringPreferencesKey("edad")
    }

    // Guardar
    suspend fun guardar(nombre: String, correo: String, edad: String) {
        context.dataStore.edit { prefs ->
            prefs[NOMBRE_KEY] = nombre
            prefs[CORREO_KEY] = correo
            prefs[EDAD_KEY] = edad
        }
    }

    // Leer — devuelve un Flow que se actualiza automáticamente
    val nombre: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[NOMBRE_KEY] ?: ""
    }

    val correo: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[CORREO_KEY] ?: ""
    }

    val edad: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[EDAD_KEY] ?: ""
    }

    // Borrar todo
    suspend fun limpiar() {
        context.dataStore.edit { it.clear() }
    }
}