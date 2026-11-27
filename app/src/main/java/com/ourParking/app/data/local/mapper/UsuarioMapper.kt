package com.ourParking.app.data.local.mapper

import com.ourParking.app.data.local.entity.UsuarioEntity
import com.ourParking.app.domain.model.Usuario

fun UsuarioEntity.toDomain(): Usuario {
    return Usuario(
        id = id_usuario,
        nombre = nombre,
        correo = correo,
        contrasena = contrasena,
        fechaRegistro = fecha_registro
    )
}

fun Usuario.toEntity(): UsuarioEntity {
    return UsuarioEntity(
        id_usuario = id,
        nombre = nombre,
        correo = correo,
        contrasena = contrasena,
        fecha_registro = fechaRegistro
    )
}