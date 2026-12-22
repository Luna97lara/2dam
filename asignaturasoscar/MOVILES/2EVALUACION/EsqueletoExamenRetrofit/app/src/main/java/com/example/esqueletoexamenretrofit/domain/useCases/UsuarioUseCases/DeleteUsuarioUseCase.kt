package com.example.esqueletoexamenretrofit.domain.useCases.UsuarioUseCases

import com.example.esqueletoexamenretrofit.data.repositories.UsuarioRepository
import javax.inject.Inject

class DeleteUsuarioUseCase @Inject constructor(
    private val usuarioRepository: UsuarioRepository
) {

}