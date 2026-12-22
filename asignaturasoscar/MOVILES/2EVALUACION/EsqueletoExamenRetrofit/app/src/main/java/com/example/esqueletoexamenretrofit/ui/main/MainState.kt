package com.example.esqueletoexamenretrofit.ui.main

import com.example.esqueletoexamenretrofit.domain.model.Juego
import com.example.esqueletoexamenretrofit.domain.model.Usuario


data class MainState (
//    val usuarios: List<Usuario>,
//    val usuarioSeleccionado: Usuario?,
//    val juegoSeleccionado: Juego?,
    val username: String? = null,
    val password: String? = null,
    val error: String? = null
)
