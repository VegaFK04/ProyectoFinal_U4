package com.example.proyectofinalunidad4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.proyectofinalunidad4.ui.theme.Componentes.PantallaPrincipal
import com.example.proyectofinalunidad4.ui.theme.ProyectoFinalUnidad4Theme
import com.example.proyectofinalunidad4.ui.theme.ViewModel.StoreViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Carga ViewModel
        val storeViewModel: StoreViewModel by viewModels()

        setContent {
            ProyectoFinalUnidad4Theme {
                // Llama estructura base
                PantallaPrincipal(viewModel = storeViewModel)
            }
        }
    }
}
