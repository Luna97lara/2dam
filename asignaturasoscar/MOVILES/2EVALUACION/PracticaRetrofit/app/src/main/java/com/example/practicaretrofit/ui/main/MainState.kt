package com.example.practicaretrofit.ui.main

import com.example.practicaretrofit.domain.model.Libro
import com.example.practicaretrofit.domain.model.Persona
import javax.inject.Inject

data class MainState @Inject constructor(
    val personas : List<Persona>,

    val libro : Libro = Libro(
        titulo = "Titulo",
        autor = "Autor",
        leido = true,
        genero = "Fantasía",
    ),

    val personaSeleccionada: Persona?,

    val libroSeleccionado : Libro?,

    val error: String? = null,
)
