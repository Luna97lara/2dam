package com.example.practicaretrofit.domain.useCases.libroUseCases

import com.example.practicaretrofit.data.repositories.Personas
import com.example.practicaretrofit.domain.model.Libro
import com.example.practicaretrofit.domain.model.Persona
import javax.inject.Inject

class DeleteLibroUseCase @Inject constructor(){

    fun deleteLibro(libro: Libro, persona: Persona?) {
        Personas.deleteLibro(libro, persona)
    }

}