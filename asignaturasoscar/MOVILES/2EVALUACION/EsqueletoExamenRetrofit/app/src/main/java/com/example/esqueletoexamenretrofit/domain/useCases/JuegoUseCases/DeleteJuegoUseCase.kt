package com.example.esqueletoexamenretrofit.domain.useCases.JuegoUseCases

import com.example.esqueletoexamenretrofit.data.repositories.JuegoRepository
import javax.inject.Inject

class DeleteJuegoUseCase  @Inject constructor(
    private val juegoRepository: JuegoRepository
)
    {
}