package com.ourParking.app.data.local.entity
//17.@Entity indica que una clase representa una tabla de la base de datos.

//17.@Dao indica que una interfaz contiene las operaciones para consultar, insertar o eliminar datos.

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "estacionamiento")
data class EstacionamientoEntity(
    @PrimaryKey(autoGenerate = true)
    val id_estacionamiento: Int = 0,

    val nombre: String,
    val direccion: String,
    val latitud: Double,
    val longitud: Double,
    val precio: Double,
    val horario: String,
    val descripcion: String,
    val disponibilidad: String
)