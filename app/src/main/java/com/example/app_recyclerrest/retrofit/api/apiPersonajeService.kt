package com.example.app_recyclerrest.retrofit.api

import com.example.app_recyclerrest.retrofit.response.ResultPersonaje
import retrofit2.Call
import retrofit2.http.GET

interface apiPersonajeService {
    @GET("character")
    fun obtenerPersonajes() : Call<ResultPersonaje>

}