package com.ourParking.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ourParking.app.di.DatabaseModule

class OurParkingViewModelFactory : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        if (modelClass.isAssignableFrom(UsuarioViewModel::class.java)) {
            return UsuarioViewModel(
                DatabaseModule.provideUsuarioRepository()
            ) as T
        }

        if (modelClass.isAssignableFrom(EstacionamientoViewModel::class.java)) {
            return EstacionamientoViewModel(
                DatabaseModule.provideEstacionamientoRepository()
            ) as T
        }

        throw IllegalArgumentException("ViewModel desconocido")
    }
}