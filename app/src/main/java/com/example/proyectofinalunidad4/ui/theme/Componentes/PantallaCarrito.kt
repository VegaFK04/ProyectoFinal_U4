package com.example.proyectofinalunidad4.ui.theme.Componentes

import com.example.proyectofinalunidad4.ui.theme.ViewModel.StoreViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage

@Composable
fun PantallaCarrito(viewModel: StoreViewModel) {
    val carrito by viewModel.carrito.collectAsState()
    val total = carrito.sumOf { it.price }

    Column(modifier = Modifier.fillMaxSize().padding(8.dp)) {
        Text(text = "Total a pagar", style = MaterialTheme.typography.headlineSmall)

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(carrito) { producto ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween // Separa el contenido del botón
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        AsyncImage(
                            model = producto.image,
                            contentDescription = null,
                            modifier = Modifier.size(50.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(text = producto.title, maxLines = 1)
                            Text(text = "$${producto.price}")
                        }
                    }

                    // Botón de eliminación
                    IconButton(onClick = { viewModel.eliminarDelCarrito(producto) }) {
                        Icon(
                            imageVector = androidx.compose.material.icons.Icons.Default.Delete,
                            contentDescription = "Eliminar producto",
                            tint = MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }
        HorizontalDivider()
        Row(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Suma:")
            Text("$${String.format("%.2f", total)}")
        }
        // Sin funcionalidad
        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Realizar compra")
        }
    }
}