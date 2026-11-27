package com.ourParking.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuario")
data class UsuarioEntity(
    @PrimaryKey(autoGenerate = true)
    val id_usuario: Int = 0,

    val nombre: String,
    val correo: String,
    val contrasena: String,
    val fecha_registro: String
)