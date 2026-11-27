package com.ourParking.app.di
//el patrón Singleton//


import com.ourParking.app.data.local.database.OurParkingDatabase
import com.ourParking.app.data.repository.UsuarioRepositoryImpl
import com.ourParking.app.data.repository.EstacionamientoRepositoryImpl
import com.ourParking.app.domain.repository.UsuarioRepository
import com.ourParking.app.domain.repository.EstacionamientoRepository
import android.content.Context
import androidx.room.Room
//8.patrón Inyección de dependencias
//proporcionar a una clase los objetos que necesita, en lugar de que los cree directamente.
//5.patrón Singleton
//21.no la utilizamos actualmente, porque la inyección de dependencias
// se realiza de forma manual con DatabaseModule.

object DatabaseModule {

    private lateinit var database: OurParkingDatabase

    fun inicializar(context: Context) {
        database = Room.databaseBuilder(
            context,
            OurParkingDatabase::class.java,
            "ourparking_db"
        ).build()
    }

    fun provideUsuarioRepository(): UsuarioRepository {
        return UsuarioRepositoryImpl(database.usuarioDao())
    }

    fun provideEstacionamientoRepository(): EstacionamientoRepository {
        return EstacionamientoRepositoryImpl(
            database.estacionamientoDao()
        )
    }
}