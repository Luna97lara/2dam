package com.example.esqueletoexamenretrofit.domain.model

import com.google.gson.annotations.SerializedName

data class Juego(
    @SerializedName ("id") var id: Integer? = null,
    @SerializedName ("nombre") var nombre: String?= null,
    @SerializedName ("foto") var foto: String?= null,
    @SerializedName ("horasJuego") var horasJuego: Integer? = null,
    @SerializedName ("usuarioId") var usuarioId: Integer? = null,
    @SerializedName ("usuario") var usuario: Usuario? = null,
)
