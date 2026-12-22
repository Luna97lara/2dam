package com.example.esqueletoexamenretrofit.domain.useCases.JuegoUseCases

import com.example.esqueletoexamenretrofit.data.repositories.JuegoRepository
import javax.inject.Inject

class CargarJuegoUseCase @Inject constructor(
    private val juegoRepository: JuegoRepository
) {
    suspend operator fun invoke() = juegoRepository.getJuegosById()
}