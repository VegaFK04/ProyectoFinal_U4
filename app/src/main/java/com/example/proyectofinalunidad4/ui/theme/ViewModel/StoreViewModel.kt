package com.example.proyectofinalunidad4.ui.theme.ViewModel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyectofinalunidad4.api.InstanciaRetrofit
import com.example.proyectofinalunidad4.ui.theme.API.NetworkResponse
import com.example.proyectofinalunidad4.ui.theme.API.Productos.FakeStore_Productos
import com.example.proyectofinalunidad4.ui.theme.API.Productos.FakeStore_ProductosItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class StoreViewModel: ViewModel() {
    private val storeApi = InstanciaRetrofit().storeApi

    // Respuesta API
    private val _productosRes = MutableLiveData<NetworkResponse<FakeStore_Productos>>()
    val productosRes = _productosRes

    // Estado de carrito
    private val _carrito = MutableStateFlow<List<FakeStore_ProductosItem>>(emptyList())
    val carrito: StateFlow<List<FakeStore_ProductosItem>> = _carrito

    init {
        getProductos()
    }

    private fun getProductos() {
        _productosRes.value = NetworkResponse.loading
        viewModelScope.launch {
            try {
                val res = storeApi.getProductos()
                if(res.isSuccessful) {
                    res.body()?.let {
                        _productosRes.value = NetworkResponse.Success(it)
                    }
                } else {
                    _productosRes.value = NetworkResponse.Error("Error")
                }
            } catch (e: Exception) {
                _productosRes.value = NetworkResponse.Error("Excepcion")
            }
        }
    }

    fun agregarAlCarrito(producto: FakeStore_ProductosItem) {
        _carrito.value = _carrito.value + producto
    }
    fun eliminarDelCarrito(producto: FakeStore_ProductosItem) {
        val listaActual = _carrito.value.toMutableList()
        listaActual.remove(producto) // Elimina solo una instancia
        _carrito.value = listaActual
    }
}
