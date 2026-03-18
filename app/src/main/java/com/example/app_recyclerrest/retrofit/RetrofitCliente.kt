package com.example.app_recyclerrest.retrofit

import com.example.app_recyclerrest.retrofit.api.apiPersonajeService
import com.example.app_recyclerrest.util.Constantes
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitCliente {

    //Configuramos el tiempo de integracion a la API REST
    private var okHttpCliente= OkHttpClient.Builder()
        .connectTimeout(1, TimeUnit.MINUTES)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        //.addInterceptor(ApiInterceptor()) -> Solor para manejo de TOKENS
        .build()

    //Creamos el objeto Retrofit
    private fun  buildRetrofit() = Retrofit.Builder()
        .baseUrl(Constantes.BASE_URL)
        .client(okHttpCliente)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
    //Enlazando el objeto retrofit con los recursos de la API REST
    val retrofitPersonajeServicio : apiPersonajeService by lazy {
        buildRetrofit().create(apiPersonajeService::class.java)
    }

}