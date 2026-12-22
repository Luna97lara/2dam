package com.example.esqueletoexamenretrofit.data.repositories

import com.example.esqueletoexamenretrofit.data.remote.api.ExamenApi
import com.example.esqueletoexamenretrofit.domain.model.Login
import okhttp3.ResponseBody
import retrofit2.Response
import javax.inject.Inject

class AuthRepository @Inject constructor(
    private val examenApi: ExamenApi
) {
    suspend fun login(login: Login): Response<ResponseBody> = examenApi.login(login)

}