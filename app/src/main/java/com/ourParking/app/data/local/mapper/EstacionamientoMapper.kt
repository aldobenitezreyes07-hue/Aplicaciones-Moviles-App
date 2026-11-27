package com.ourParking.app.data.local.mapper

import com.ourParking.app.data.local.entity.EstacionamientoEntity
import com.ourParking.app.domain.model.Estacionamiento

fun EstacionamientoEntity.toDomain(): Estacionamiento {
    return Estacionamiento(
        id = id_estacionamiento,
        nombre = nombre,
        direccion = direccion,
        latitud = latitud,
        longitud = longitud,
        precio = precio,
        horario = horario,
        descripcion = descripcion,
        disponibilidad = disponibilidad
    )
}

fun Estacionamiento.toEntity(): EstacionamientoEntity {
    return EstacionamientoEntity(
        id_estacionamiento = id,
        nombre = nombre,
        direccion = direccion,
        latitud = latitud,
        longitud = longitud,
        precio = precio,
        horario = horario,
        descripcion = descripcion,
        disponibilidad = disponibilidad
    )
}