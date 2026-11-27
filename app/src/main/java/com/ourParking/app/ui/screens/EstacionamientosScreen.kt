package com.ourParking.app.ui.screens
//6.patrón UDF
//Consiste en que los datos siguen una sola dirección
//7.patrón Observer
//Observer permite que un componente observe los cambios de otro componente
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ourParking.app.domain.model.Estacionamiento
import com.ourParking.app.viewmodel.EstacionamientoViewModel
import com.ourParking.app.viewmodel.OurParkingViewModelFactory

@Composable
fun EstacionamientosScreen() {

    val viewModel: EstacionamientoViewModel = viewModel(
        factory = OurParkingViewModelFactory()
    )

    val estacionamientos by viewModel.estacionamientos.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "OurParking",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                viewModel.insertarEstacionamiento(
                    Estacionamiento(
                        nombre = "Parking Centro",
                        direccion = "Centro de Tula, Hidalgo",
                        latitud = 20.051,
                        longitud = -99.343,
                        precio = 25.0,
                        horario = "08:00 - 20:00",
                        descripcion = "Estacionamiento cerca del centro",
                        disponibilidad = "Disponible"
                    )
                )
            }
        ) {
            Text("Agregar estacionamiento de prueba")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {

            items(estacionamientos) { estacionamiento ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {

                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {

                        Text(estacionamiento.nombre)

                        Text(estacionamiento.direccion)

                        Text("Precio: $${estacionamiento.precio}")

                        Text("Horario: ${estacionamiento.horario}")

                        Text("Estado: ${estacionamiento.disponibilidad}")
                    }
                }
            }
        }
    }
}