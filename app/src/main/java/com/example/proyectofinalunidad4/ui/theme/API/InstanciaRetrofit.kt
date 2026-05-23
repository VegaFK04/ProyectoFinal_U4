package com.example.proyectofinalunidad4.api

import com.example.proyectofinalunidad4.ui.theme.API.StoreApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Singleton de red
class InstanciaRetrofit {
    private val BURL = "https://fakestoreapi.com"

    private fun getInstance(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BURL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val storeApi: StoreApi = getInstance().create(StoreApi::class.java)
}