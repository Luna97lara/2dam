package com.example.practicaretrofit.domain.useCases.personaUseCases

import com.example.practicaretrofit.data.repositories.Personas
import com.example.practicaretrofit.domain.model.Persona
import javax.inject.Inject

class DeletePersonaUseCase @Inject constructor(){

    fun deletePersona(persona: Persona?) :Boolean{
        return Personas.deletePersona(persona)
    }

}