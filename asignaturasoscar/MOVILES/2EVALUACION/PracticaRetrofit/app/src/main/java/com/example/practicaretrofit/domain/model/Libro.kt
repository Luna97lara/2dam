package com.example.practicaretrofit.domain.model

data class Libro(
    val titulo: String,
    val autor: String,
    val genero: String,
    var leido: Boolean,
)
