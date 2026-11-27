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
fun HomeScreen(
    onBuscarEstacionamientos: () -> Unit = {},
    onVerPerfil: () -> Unit = {},
    onVerReservas: () -> Unit = {}
) {

    val azulOscuro = Color(0xFF0B0B2F)
    val azul = Color(0xFF1565C0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6FA))
            .padding(20.dp)
    ) {

        // Encabezado
        Text(
            text = "OurParking",
            style = MaterialTheme.typography.headlineLarge,
            color = azulOscuro
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "¡Bienvenido!",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "Encuentra un lugar para estacionar.",
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Buscador
        var busqueda by remember {
            mutableStateOf("")
        }

        OutlinedTextField(
            value = busqueda,
            onValueChange = { busqueda = it },
            label = {
                Text("Buscar ubicación")
            },
            placeholder = {
                Text("¿Dónde quieres estacionarte?")
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Botón de búsqueda
        Button(
            onClick = onBuscarEstacionamientos,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = azulOscuro
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("Buscar estacionamientos")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Sección de opciones
        Text(
            text = "¿Qué necesitas?",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Estacionamientos",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "Consulta lugares disponibles cerca de ti."
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = onBuscarEstacionamientos
                ) {
                    Text("Ver estacionamientos")
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Mis reservas",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "Consulta tus reservaciones."
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = onVerReservas
                ) {
                    Text("Ver reservas")
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Text(
                    text = "Mi perfil",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "Consulta tus datos personales."
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = onVerPerfil
                ) {
                    Text("Ver perfil")
                }
            }
        }
    }
}