package com.example.esqueletoexamenretrofit.ui.main

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.esqueletoexamenretrofit.domain.model.Juego
import com.example.esqueletoexamenretrofit.domain.model.Usuario
import com.example.esqueletoexamenretrofit.domain.useCases.JuegoUseCases.CargarJuegoUseCase
import com.example.esqueletoexamenretrofit.domain.useCases.LoginUseCases.LoginUseCase
import com.example.esqueletoexamenretrofit.domain.useCases.UsuarioUseCases.CargarUsuariosUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.copy

@HiltViewModel
class MainViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val cargarUsuariosUseCase: CargarUsuariosUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(
        MainState(
//            usuarios = listOf(),
//            usuarioSeleccionado = null,
//            juegoSeleccionado = null
        )
    )

    val state: StateFlow<MainState> = _state.asStateFlow()

    init {

    }

    fun cargarPostUsuarios()
    {
        viewModelScope.launch {
           cargarUsuariosUseCase.invoke()
        }
    }

//    fun handleSelectUsuario(usuario: Usuario){
//        if(state.value.usuarioSeleccionado!=usuario){
//            _state.update {
//                it.copy(
//                    usuarioSeleccionado = usuario,
//                    juegoSeleccionado = null
//                )
//            }
//        } else {
//            _state.update {
//                it.copy(
//                    usuarioSeleccionado = null,
//                    juegoSeleccionado = null
//                )
//            }
//        }
//    }
//
//    fun handleSelectJuego(juego: Juego) {
//        if(state.value.juegoSeleccionado!=juego){
//            _state.update {
//                it.copy(
//                    juegoSeleccionado = juego
//                )
//            }
//        } else {
//            _state.update {
//                it.copy(
//                    juegoSeleccionado = null,
//                )
//            }
//        }
//    }


    fun login(){
        viewModelScope.launch{
            try {
                val username = state.value.username
                val password = state.value.password
                if(username!=null && password!=null){
                    val response = loginUseCase(username, password)
                    val cuerpo =
                        if (response.isSuccessful) response.body() else response.errorBody()
                    val texto = cuerpo?.use { it.string()}.orEmpty()
                    Log.d("Login", "Código: ${response.code()} - $texto")
                    _state.update {
                        it.copy(
                            error =  "Mensaje Login: $texto"
                        )
                    }
                } else {
                    _state.update {
                        it.copy(
                            error = "Introduce usuario y contraseña"
                        )
                    }
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        error = "Error en login"
                    )
                }
            }
        }
    }
    fun handleChangeUsername(username: String) {
        _state.update {
            it.copy(
                username = username
            )
        }
    }
    fun handleChangePassword(password: String) {
        _state.update {
            it.copy(
                password = password
            )
        }
    }

    fun limpiarError() {
        _state.update {
            it.copy(
                error = null
            )
        }
    }

}