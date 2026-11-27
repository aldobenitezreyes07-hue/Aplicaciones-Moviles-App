package com.ourParking.app.ui.screens



import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TipoUsuarioScreen(
    onContinuar: (String) -> Unit,
    onRegresar: () -> Unit
) {
    var tipoSeleccionado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        TextButton(onClick = onRegresar) {
            Text("← Regresar")
        }

        Text(
            text = "¿Cómo usarás OurParking?",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Elige el perfil que mejor se adapte a tu cuenta.")

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            onClick = { tipoSeleccionado = "Conductor" },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (tipoSeleccionado == "Conductor")
                    MaterialTheme.colorScheme.primaryContainer
                else MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    "🚘 Conductor",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Busca estacionamientos cerca de ti, " +
                            "consulta precios y realiza reservaciones."
                )

                if (tipoSeleccionado == "Conductor") {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("✓ Seleccionado")
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            onClick = { tipoSeleccionado = "Propietario" },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (tipoSeleccionado == "Propietario")
                    MaterialTheme.colorScheme.primaryContainer
                else MaterialTheme.colorScheme.surface
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Text(
                    "🅿 Propietario",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    "Publica y administra tus estacionamientos, " +
                            "horarios, precios y disponibilidad."
                )

                if (tipoSeleccionado == "Propietario") {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("✓ Seleccionado")
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                onContinuar(tipoSeleccionado)
            },
            enabled = tipoSeleccionado.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
        ) {
            Text("Continuar")
        }
    }
}