package com.example.proyectofinalunidad4.ui.theme.API


// Manejo de estados
sealed class NetworkResponse<out T>{
    data class Success<out T>(val data: T): NetworkResponse<T>()
    data class Error(val Message: String): NetworkResponse<Nothing>()
    object loading: NetworkResponse<Nothing>()
}