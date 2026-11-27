package com.ourParking.app.data.repository

import com.ourParking.app.data.local.dao.EstacionamientoDao
import com.ourParking.app.data.local.mapper.toDomain
import com.ourParking.app.data.local.mapper.toEntity
import com.ourParking.app.domain.model.Estacionamiento
import com.ourParking.app.domain.repository.EstacionamientoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class EstacionamientoRepositoryImpl(
    private val estacionamientoDao: EstacionamientoDao
) : EstacionamientoRepository {

    override suspend fun insertarEstacionamiento(
        estacionamiento: Estacionamiento
    ) {
        estacionamientoDao.insertarEstacionamiento(
            estacionamiento.toEntity()
        )
    }

    override fun obtenerEstacionamientos(): Flow<List<Estacionamiento>> {
        return estacionamientoDao.obtenerEstacionamientos().map { lista ->
            lista.map { it.toDomain() }
        }
    }

    override suspend fun buscarPorId(id: Int): Estacionamiento? {
        return estacionamientoDao.buscarPorId(id)?.toDomain()
    }
}