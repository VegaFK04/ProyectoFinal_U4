package com.example.proyectofinalunidad4.ui.theme.Componentes

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.proyectofinalunidad4.ui.theme.ViewModel.StoreViewModel

@Composable
fun PantallaPrincipal(viewModel: StoreViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = currentRoute == "productos",
                    onClick = { navController.navigate("productos") },
                    icon = { Icon(Icons.Filled.Home, contentDescription = "Productos") }
                )
                NavigationBarItem(
                    selected = currentRoute == "carrito",
                    onClick = { navController.navigate("carrito") },
                    icon = { Icon(Icons.Filled.ShoppingCart, contentDescription = "Carrito") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "productos",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("productos") { PantallaProductos(viewModel) }
            composable("carrito") { PantallaCarrito(viewModel) }
        }
    }
}