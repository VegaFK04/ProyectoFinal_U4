package com.example.proyectofinalunidad4.ui.theme.API

import com.example.proyectofinalunidad4.ui.theme.API.Productos.FakeStore_Productos
import retrofit2.Response
import retrofit2.http.GET

interface StoreApi {
    @GET("/products")
    suspend fun getProductos(): Response<FakeStore_Productos>
}