package com.ourParking.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import com.ourParking.app.data.local.entity.EstacionamientoEntity
//11.función suspend
//12.anotaciones se usan para implementar la biblioteca Room
@Dao
interface EstacionamientoDao {

    @Insert
    suspend fun insertarEstacionamiento(
        estacionamiento: EstacionamientoEntity
    )

    @Query("SELECT * FROM estacionamiento")
    fun obtenerEstacionamientos(): Flow<List<EstacionamientoEntity>>

    @Query("SELECT * FROM estacionamiento WHERE id_estacionamiento = :id")
    suspend fun buscarPorId(id: Int): EstacionamientoEntity?

    @Query("DELETE FROM estacionamiento WHERE id_estacionamiento = :id")
    suspend fun eliminarEstacionamiento(id: Int)
}