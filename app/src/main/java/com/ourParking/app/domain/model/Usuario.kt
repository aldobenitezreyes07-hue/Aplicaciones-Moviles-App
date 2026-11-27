package com.ourParking.app.domain.model

data class Usuario(
    val id: Int = 0,
    val nombre: String,
    val correo: String,
    val contrasena: String,
    val fechaRegistro: String
)