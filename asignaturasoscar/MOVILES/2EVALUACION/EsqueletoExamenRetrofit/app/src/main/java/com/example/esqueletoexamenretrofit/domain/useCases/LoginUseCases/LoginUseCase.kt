package com.example.esqueletoexamenretrofit.domain.useCases.LoginUseCases

import com.example.esqueletoexamenretrofit.data.repositories.AuthRepository
import com.example.esqueletoexamenretrofit.domain.model.Login
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository : AuthRepository
){
    suspend operator fun invoke(username : String, password : String) = authRepository.login(
        Login(
            username,
            password
        )
    )

}