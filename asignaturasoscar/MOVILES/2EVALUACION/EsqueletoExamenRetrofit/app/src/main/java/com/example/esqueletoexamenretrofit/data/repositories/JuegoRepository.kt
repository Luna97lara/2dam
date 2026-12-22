package com.example.esqueletoexamenretrofit.data.repositories

import android.util.Log
import com.example.esqueletoexamenretrofit.data.commons.DataConstantes
import com.example.esqueletoexamenretrofit.data.commons.ErrorHandler
import com.example.esqueletoexamenretrofit.data.commons.NetworkResult
import com.example.esqueletoexamenretrofit.data.remote.api.ExamenApi
import com.example.esqueletoexamenretrofit.domain.model.Juego
import retrofit2.HttpException
import javax.inject.Inject

class JuegoRepository @Inject constructor(
    private val examenApi: ExamenApi
) {

    suspend fun getJuegosById(): NetworkResult<List<Juego>> {
        return try {
            val response = examenApi.getJuegosById()
            NetworkResult.Success(response)
        } catch (e: HttpException) {
            Log.d(
                "JuegoRepository",
                String.format(DataConstantes.LOG_HTTP_ERROR, e.code(), e.message())
            )
            NetworkResult.Error(ErrorHandler.getErrorMessage(e.code()))
        } catch (e: Exception) {
            Log.d(
                "JuegoRepository",
                String.format(DataConstantes.LOG_NETWORK_ERROR, e.localizedMessage)
            )
            NetworkResult.Error(ErrorHandler.getNetworkErrorMessage(e))
        }
    }
}
