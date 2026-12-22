package com.example.esqueletoexamenretrofit.data.remote.api

import com.example.esqueletoexamenretrofit.domain.model.Juego
import com.example.esqueletoexamenretrofit.domain.model.Login
import com.example.esqueletoexamenretrofit.domain.model.Usuario
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST

interface ExamenApi {
    @POST("api/auth/login")
    suspend fun login(
        @Body login: Login
    ): Response<ResponseBody>

    @GET("rest/usuarios")
    suspend fun getAllUsers(): List<Usuario>

    @GET("rest/juegos/{id}")
    suspend fun getJuegosById(): List<Juego>


}