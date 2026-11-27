package com.ourParking.app.domain.repository
//9.el patrón Repository

import com.ourParking.app.domain.model.Estacionamiento
import kotlinx.coroutines.flow.Flow

interface EstacionamientoRepository {

    suspend fun insertarEstacionamiento(
        estacionamiento: Estacionamiento
    )

    fun obtenerEstacionamientos(): Flow<List<Estacionamiento>>

    suspend fun buscarPorId(id: Int): Estacionamiento?
}