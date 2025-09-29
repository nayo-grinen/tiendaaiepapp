package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

@Composable
fun DispatchScreen() {
    var totalCompraText by remember { mutableStateOf("") }
    var distanciaText by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf<String?>(null) }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text("Cálculo de Despacho", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = totalCompraText,
            onValueChange = { totalCompraText = it },
            label = { Text("Total de compra ($ CLP)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = distanciaText,
            onValueChange = { distanciaText = it },
            label = { Text("Distancia (km)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                val total = totalCompraText.toDoubleOrNull()
                val distancia = distanciaText.toDoubleOrNull()

                if (total == null || distancia == null) {
                    error = "Ingresa números válidos en total y distancia."
                    resultado = null
                } else {
                    error = null
                    val costo = calcularDespacho(total, distancia)
                    resultado = if (costo == 0.0) {
                        "Despacho GRATIS (compra ≥ $50.000 y ≤ 20 km)"
                    } else {
                        "Costo de despacho: ${formatCLP(costo)}"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Calcular")
        }

        Spacer(Modifier.height(16.dp))

        if (error != null) {
            Text(error!!, color = MaterialTheme.colorScheme.error)
        } else if (resultado != null) {
            Text(resultado!!, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

private fun calcularDespacho(total: Double, distanciaKm: Double): Double {
    return when {
        total >= 50_000 && distanciaKm <= 20.0 -> 0.0
        total in 25_000.0..49_999.0 -> 150.0 * distanciaKm
        else -> 300.0 * distanciaKm
    }
}

private fun formatCLP(value: Double): String {
    val nf = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
    return nf.format(value)
}
