package com.example.esqueletoexamenretrofit.domain.model

import com.google.gson.annotations.SerializedName

data class Usuario(
    @SerializedName ("id") var id: Integer? = null,
    @SerializedName ("username") var username: String?= null,
    @SerializedName ("email") var email: String?= null,
    @SerializedName ("nombre") var nombre: String?= null,
    @SerializedName ("foto") var foto: String?= null,
    @SerializedName ("activado") var activado: Boolean= false,
    @SerializedName ("twoFactorEnabled") var twoFactorEnabled: Boolean= false,
    )
