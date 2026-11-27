package com.ourParking.app.domain.repository

import com.ourParking.app.domain.model.Usuario
import kotlinx.coroutines.flow.Flow

interface UsuarioRepository {

    suspend fun insertarUsuario(usuario: Usuario)

    fun obtenerUsuarios(): Flow<List<Usuario>>

    suspend fun buscarPorCorreo(correo: String): Usuario?
}