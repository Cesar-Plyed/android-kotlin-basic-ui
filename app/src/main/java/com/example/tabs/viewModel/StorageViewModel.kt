package com.example.tabs.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tabs.storage.UserDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// viewModel/StorageViewModel.kt
class StorageViewModel(application: Application) : AndroidViewModel(application) {

    private val dataStore = UserDataStore(application)

    // Lee los datos como StateFlow
    val nombre = dataStore.nombre.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = ""
    )

    val correo = dataStore.correo.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = ""
    )

    val edad = dataStore.edad.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(),
        initialValue = ""
    )

    fun guardar(nombre: String, correo: String, edad: String) {
        viewModelScope.launch {
            dataStore.guardar(nombre, correo, edad)
        }
    }

    fun limpiar() {
        viewModelScope.launch {
            dataStore.limpiar()
        }
    }
}