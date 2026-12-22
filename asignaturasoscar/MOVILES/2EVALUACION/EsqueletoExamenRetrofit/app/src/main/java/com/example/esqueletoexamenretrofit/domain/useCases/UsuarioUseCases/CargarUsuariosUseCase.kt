package com.example.esqueletoexamenretrofit.domain.useCases.UsuarioUseCases

import com.example.esqueletoexamenretrofit.data.repositories.UsuarioRepository
import javax.inject.Inject

class CargarUsuariosUseCase @Inject constructor(
    private val usuarioRepository: UsuarioRepository
) {
    suspend operator fun invoke() = usuarioRepository.getAllUsers()
}