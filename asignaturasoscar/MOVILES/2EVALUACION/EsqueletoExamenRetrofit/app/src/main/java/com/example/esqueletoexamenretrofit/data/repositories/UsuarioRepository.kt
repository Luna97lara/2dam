package com.example.esqueletoexamenretrofit.data.repositories

import android.util.Log
import com.example.esqueletoexamenretrofit.data.commons.DataConstantes
import com.example.esqueletoexamenretrofit.data.commons.ErrorHandler
import com.example.esqueletoexamenretrofit.data.commons.NetworkResult
import com.example.esqueletoexamenretrofit.data.remote.api.ExamenApi
import com.example.esqueletoexamenretrofit.domain.model.Usuario
import retrofit2.HttpException
import javax.inject.Inject

class UsuarioRepository @Inject constructor(
    private val examenApi: ExamenApi
) {
    suspend fun getAllUsers(): NetworkResult<List<Usuario>> {
        return try {
            val response = examenApi.getAllUsers()
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d("UsuarioRepository",String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message()))
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d("UsuarioRepository", String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage))
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }


}