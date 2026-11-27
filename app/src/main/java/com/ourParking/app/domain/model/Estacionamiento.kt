package com.ourParking.app.domain.model
//patrón UDF
data class Estacionamiento(
    val id: Int = 0,
    val nombre: String,
    val direccion: String,
    val latitud: Double,
    val longitud: Double,
    val precio: Double,
    val horario: String,
    val descripcion: String,
    val disponibilidad: String
)