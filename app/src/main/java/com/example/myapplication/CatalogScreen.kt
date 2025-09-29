package com.example.myapplication

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.text.NumberFormat
import java.util.Locale

data class Product(val id: Int, val name: String, val price: Double)

@Composable
fun CatalogScreen(
    onCheckout: (total: Double) -> Unit = {}  // opcional para navegar a "Despacho" si quieres
) {
    // Catálogo base (puedes editar nombres/precios)
    val products = remember {
        listOf(
            Product(1, "Arroz 1kg", 1200.0),
            Product(2, "Leche 1L", 900.0),
            Product(3, "Pan 1kg", 1500.0),
            Product(4, "Carne (congelada) 1kg", 8000.0),
            Product(5, "Mariscos (congelados) 1kg", 12000.0),
            Product(6, "Aceite 1L", 2700.0),
            Product(7, "Fideos 400g", 950.0),
        )
    }

    // Cantidades por producto (id -> qty)
    val quantities = remember { mutableStateMapOf<Int, Int>() }
    // Total
    val total = remember(quantities) {
        derivedStateOf {
            products.sumOf { p -> (quantities[p.id] ?: 0) * p.price }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("Catálogo de productos", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(products, key = { it.id }) { product ->
                ProductRow(
                    product = product,
                    quantity = quantities[product.id] ?: 0,
                    onIncrease = {
                        val current = quantities[product.id] ?: 0
                        quantities[product.id] = current + 1
                    },
                    onDecrease = {
                        val current = quantities[product.id] ?: 0
                        if (current > 0) quantities[product.id] = current - 1
                    }
                )
            }
        }

        Spacer(Modifier.height(12.dp))

        // Footer con total y botón
        Card(Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Total", style = MaterialTheme.typography.bodyMedium)
                    Text(
                        formatCLP(total.value),
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
                Button(
                    enabled = total.value > 0.0,
                    onClick = { onCheckout(total.value) }
                ) {
                    Text("Finalizar compra")
                }
            }
        }
    }
}

@Composable
private fun ProductRow(
    product: Product,
    quantity: Int,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
) {
    Card(Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(product.name, style = MaterialTheme.typography.titleMedium)
                Text(formatCLP(product.price), style = MaterialTheme.typography.bodyMedium)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                OutlinedButton(onClick = onDecrease, enabled = quantity > 0) { Text("−") }
                Text(
                    quantity.toString(),
                    modifier = Modifier.padding(horizontal = 12.dp),
                    style = MaterialTheme.typography.titleMedium
                )
                Button(onClick = onIncrease) { Text("+") }
            }
        }
    }
}

private fun formatCLP(value: Double): String {
    val nf = NumberFormat.getCurrencyInstance(Locale("es", "CL"))
    return nf.format(value)
}
