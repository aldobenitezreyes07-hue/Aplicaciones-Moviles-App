package com.ourParking.app.data.repository

import com.ourParking.app.data.local.dao.UsuarioDao
import com.ourParking.app.data.local.mapper.toDomain
import com.ourParking.app.data.local.mapper.toEntity
import com.ourParking.app.domain.model.Usuario
import com.ourParking.app.domain.repository.UsuarioRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class UsuarioRepositoryImpl(
    private val usuarioDao: UsuarioDao
) : UsuarioRepository {

    override suspend fun insertarUsuario(usuario: Usuario) {
        usuarioDao.insertarUsuario(usuario.toEntity())
    }

    override fun obtenerUsuarios(): Flow<List<Usuario>> {
        return usuarioDao.obtenerUsuarios().map { lista ->
            lista.map { it.toDomain() }
        }
    }

    override suspend fun buscarPorCorreo(correo: String): Usuario? {
        return usuarioDao.buscarPorCorreo(correo)?.toDomain()
    }
}