package com.example.bposeguros.data.remote

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ClienteRetrofit {
    // Emulador: http://10.0.2.2:8080/
    private const val URL_GATEWAY = "http://10.0.2.2:8080/"

    private val okHttp = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(20, TimeUnit.SECONDS)
        .build()

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(URL_GATEWAY)
            .client(okHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val usuarios: UsuarioApi by lazy { retrofit.create(UsuarioApi::class.java) }
    val siniestros: SiniestrosApi by lazy { retrofit.create(SiniestrosApi::class.java) }
    val notificaciones: NotificacionesApi by lazy { retrofit.create(NotificacionesApi::class.java) }
}
