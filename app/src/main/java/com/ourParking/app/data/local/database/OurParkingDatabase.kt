package com.ourParking.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ourParking.app.data.local.dao.UsuarioDao
import com.ourParking.app.data.local.dao.EstacionamientoDao
import com.ourParking.app.data.local.entity.UsuarioEntity
import com.ourParking.app.data.local.entity.EstacionamientoEntity
//12.anotaciones se usan para implementar la biblioteca Room

@Database(
    entities = [
        UsuarioEntity::class,
        EstacionamientoEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class OurParkingDatabase : RoomDatabase() {

    abstract fun usuarioDao(): UsuarioDao

    abstract fun estacionamientoDao(): EstacionamientoDao
}