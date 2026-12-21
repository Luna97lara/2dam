package com.example.practicaretrofit.domain.useCases.libroUseCases

import com.example.practicaretrofit.data.repositories.Personas
import com.example.practicaretrofit.domain.model.Libro
import com.example.practicaretrofit.domain.model.Persona
import javax.inject.Inject

class ChangeLeidoUseCase @Inject constructor(){

    fun changeLeido(libro: Libro?, leido: Boolean, persona: Persona?){
        Personas.changeLeido(libro, leido, persona)
    }

}