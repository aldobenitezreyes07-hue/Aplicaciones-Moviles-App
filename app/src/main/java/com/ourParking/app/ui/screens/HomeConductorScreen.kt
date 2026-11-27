package com.ourParking.app.ui.screens



import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun HomeConductorScreen(
    onBuscar: () -> Unit = {},
    onPerfil: () -> Unit = {}
) {
    val azul = Color(0xFF1565C0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6FA))
            .padding(16.dp)
    ) {

        Text("Buenos días ☀️", color = Color.Gray)

        Text(
            "Juan",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = "",
            onValueChange = {},
            placeholder = { Text("Buscar estacionamiento...") },
            modifier = Modifier.fillMaxWidth(),
            enabled = false
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onBuscar,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buscar estacionamientos")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Cerca de ti",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Área visual que representa el mapa
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(190.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFDCE8D8))
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("🅿️", color = azul)
                    Text("🅿️", color = azul)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("🅿️")
                    Text("📍")
                    Text("🅿️")
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("🅿️")
                    Text("🅿️")
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                "Estacionamientos cercanos",
                style = MaterialTheme.typography.titleMedium
            )

            TextButton(onClick = onBuscar) {
                Text("Ver todos")
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text("Estacionamiento Centro Premium")

                Text("📍 A 200 metros")

                Text("⭐ 4.8")

                Text(
                    "$35 por hora",
                    color = azul,
                    style = MaterialTheme.typography.titleMedium
                )

                Button(
                    onClick = onBuscar
                ) {
                    Text("Ver estacionamiento")
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            TextButton(onClick = {}) {
                Text("Inicio")
            }

            TextButton(onClick = onBuscar) {
                Text("Mapa")
            }

            TextButton(onClick = {}) {
                Text("Reservas")
            }

            TextButton(onClick = onPerfil) {
                Text("Perfil")
            }
        }
    }
}