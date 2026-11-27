package com.ourParking.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ourParking.app.domain.model.Estacionamiento
import com.ourParking.app.domain.repository.EstacionamientoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
//13.ViewModel

class EstacionamientoViewModel(
    private val repository: EstacionamientoRepository
) : ViewModel() {

    val estacionamientos = repository.obtenerEstacionamientos()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun insertarEstacionamiento(estacionamiento: Estacionamiento) {
        viewModelScope.launch {
            repository.insertarEstacionamiento(estacionamiento)
        }
    }
}