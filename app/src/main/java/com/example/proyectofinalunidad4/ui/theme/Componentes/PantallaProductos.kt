package com.example.proyectofinalunidad4.ui.theme.Componentes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.proyectofinalunidad4.ui.theme.API.NetworkResponse
import com.example.proyectofinalunidad4.ui.theme.ViewModel.StoreViewModel

@Composable
fun PantallaProductos(viewModel: StoreViewModel) {
    val resultado = viewModel.productosRes.observeAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        when(val result = resultado.value) {
            is NetworkResponse.Error -> Text(text = result.Message)
            NetworkResponse.loading -> Text(text = "Cargando...")
            is NetworkResponse.Success -> {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(result.data) { producto ->
                        Card(modifier = Modifier.padding(8.dp).fillMaxWidth()) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                // Imagen web
                                AsyncImage(
                                    model = producto.image,
                                    contentDescription = null,
                                    modifier = Modifier.size(150.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(text = producto.title)
                                Text(text = "$${producto.price}")
                                Button(onClick = { viewModel.agregarAlCarrito(producto) }) {
                                    Text("Agregar")
                                }
                            }
                        }
                    }
                }
            }
            else -> {}
        }
    }
}