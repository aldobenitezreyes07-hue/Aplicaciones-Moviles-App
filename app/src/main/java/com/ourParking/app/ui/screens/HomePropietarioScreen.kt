package com.ourParking.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun HomePropietarioScreen(
    onRegistrarOtroEspacio: () -> Unit = {},
    onVerReservas: () -> Unit = {}
) {
    val azul = Color(0xFF1565C0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF4F6FA))
            .padding(16.dp)
    ) {

        // Panel superior
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = azul
            ),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    "Panel de Propietario",
                    color = Color.White
                )

                Text(
                    "Bienvenido, Carlos",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "Hoy\n\$1,240",
                        color = Color.White
                    )

                    Text(
                        "Ocupación\n18/24",
                        color = Color.White
                    )

                    Text(
                        "Reservas\n23",
                        color = Color.White
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Ingresos esta semana",
            style = MaterialTheme.typography.titleMedium
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    "\$3,730",
                    color = azul,
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Gráfica ilustrativa
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    val alturas = listOf(
                        35, 50, 40, 65, 80, 55, 30
                    )

                    alturas.forEach { altura ->
                        Box(
                            modifier = Modifier
                                .width(15.dp)
                                .height(altura.dp)
                                .background(
                                    azul,
                                    RoundedCornerShape(4.dp)
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Lun     Mar     Mié     Jue     Vie     Sáb     Dom",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Ocupación del día",
            style = MaterialTheme.typography.titleMedium
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    val alturas = listOf(
                        30, 55, 80, 60, 85, 50, 35
                    )

                    alturas.forEachIndexed { index, altura ->

                        val colorBarra =
                            if (index == 2 || index == 4)
                                Color(0xFF2E7D32)
                            else azul

                        Box(
                            modifier = Modifier
                                .width(20.dp)
                                .height(altura.dp)
                                .background(
                                    colorBarra,
                                    RoundedCornerShape(4.dp)
                                )
                        )
                    }
                }

                Text(
                    "8am     11am    2pm     4pm     6pm     8pm",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Acciones rápidas",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onRegistrarOtroEspacio,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar otro estacionamiento")
        }

        OutlinedButton(
            onClick = onVerReservas,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Ver reservaciones")
        }
    }
}