package com.example.practicaretrofit.domain.useCases.libroUseCases

import com.example.practicaretrofit.data.repositories.Personas
import com.example.practicaretrofit.domain.model.Libro
import com.example.practicaretrofit.domain.model.Persona
import javax.inject.Inject

class AddLibroUseCase @Inject constructor(){
    fun addLibro(libro: Libro, persona: Persona?){
        Personas.addLibro(libro, persona)
    }
}