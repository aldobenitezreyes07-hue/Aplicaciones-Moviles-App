package com.ourParking.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ourParking.app.domain.model.Usuario
import com.ourParking.app.domain.repository.UsuarioRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
//13.ViewModel
//20.Las funciones se declaran con la palabra reservada fun.
class UsuarioViewModel(
    private val repository: UsuarioRepository
) : ViewModel() {

    val usuarios = repository.obtenerUsuarios()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun registrarUsuario(usuario: Usuario) {
        viewModelScope.launch {
            repository.insertarUsuario(usuario)
        }
    }

    fun buscarUsuario(correo: String) {
        viewModelScope.launch {
            val usuario = repository.buscarPorCorreo(correo)
            // Aquí se puede procesar el resultado
        }
    }
}