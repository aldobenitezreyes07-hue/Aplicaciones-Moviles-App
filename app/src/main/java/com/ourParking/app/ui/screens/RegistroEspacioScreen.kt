package com.ourParking.app.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RegistroEspacioScreen(
    onTerminar: () -> Unit,
    onRegresar: () -> Unit
) {
    var paso by remember { mutableIntStateOf(1) }

    var nombre by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var vehiculos by remember { mutableStateOf("Mixto") }

    var cajones by remember { mutableStateOf("10") }
    var precioHora by remember { mutableStateOf("35") }
    var precioDia by remember { mutableStateOf("180") }
    var precioSemana by remember { mutableStateOf("900") }
    var precioMes by remember { mutableStateOf("3200") }

    var apertura by remember { mutableStateOf("07:00 a. m.") }
    var cierre by remember { mutableStateOf("10:00 p. m.") }

    val dias = listOf("Lun", "Mar", "Mié", "Jue", "Vie", "Sáb", "Dom")
    val diasSeleccionados = remember { mutableStateListOf<String>() }

    val servicios = listOf(
        "Techo",
        "Cámaras",
        "Vigilancia 24/7",
        "WiFi",
        "Cargadores EV",
        "Lavado",
        "Discapacitados",
        "Motocicletas"
    )

    val serviciosSeleccionados =
        remember { mutableStateListOf<String>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        TextButton(
            onClick = {
                if (paso == 1) onRegresar()
                else paso--
            }
        ) {
            Text("← Anterior")
        }

        Text(
            "Registrar Espacio",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("Paso $paso de 3")

        LinearProgressIndicator(
            progress = { paso / 3f },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        // PASO 1
        if (paso == 1) {

            Text("Información básica")

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del espacio") },
                placeholder = { Text("Ej. Estacionamiento Centro Norte") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección completa") },
                placeholder = { Text("Calle, colonia, ciudad") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = descripcion,
                onValueChange = { descripcion = it },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            OutlinedTextField(
                value = vehiculos,
                onValueChange = { vehiculos = it },
                label = { Text("Tipo de vehículos") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // PASO 2
        if (paso == 2) {

            Text("Capacidad y precios")

            OutlinedTextField(
                value = cajones,
                onValueChange = { cajones = it },
                label = { Text("Número de cajones") },
                modifier = Modifier.fillMaxWidth()
            )

            Text("Total de espacios disponibles en tu propiedad.")

            OutlinedTextField(
                value = precioHora,
                onValueChange = { precioHora = it },
                label = { Text("Precio por hora (MXN)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = precioDia,
                onValueChange = { precioDia = it },
                label = { Text("Precio por día (MXN)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = precioSemana,
                onValueChange = { precioSemana = it },
                label = { Text("Precio por semana (MXN)") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = precioMes,
                onValueChange = { precioMes = it },
                label = { Text("Precio por mes (MXN)") },
                modifier = Modifier.fillMaxWidth()
            )
        }

        // PASO 3
        if (paso == 3) {

            Text("Horarios y servicios")

            OutlinedTextField(
                value = apertura,
                onValueChange = { apertura = it },
                label = { Text("Apertura") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = cierre,
                onValueChange = { cierre = it },
                label = { Text("Cierre") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text("Días de operación")

            dias.forEach { dia ->
                Row {
                    Checkbox(
                        checked = dia in diasSeleccionados,
                        onCheckedChange = { seleccionado ->
                            if (seleccionado) {
                                diasSeleccionados.add(dia)
                            } else {
                                diasSeleccionados.remove(dia)
                            }
                        }
                    )

                    Text(
                        dia,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text("Servicios disponibles")

            servicios.forEach { servicio ->
                Row {
                    Checkbox(
                        checked = servicio in serviciosSeleccionados,
                        onCheckedChange = { seleccionado ->
                            if (seleccionado) {
                                serviciosSeleccionados.add(servicio)
                            } else {
                                serviciosSeleccionados.remove(servicio)
                            }
                        }
                    )

                    Text(
                        servicio,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (paso < 3) {
                    paso++
                } else {
                    onTerminar()
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text(
                if (paso == 3) "Registrar espacio" else "Siguiente →"
            )
        }
    }
}