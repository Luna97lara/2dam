package com.example.esqueletoexamenretrofit.ui.commons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.esqueletoexamenretrofit.domain.model.Usuario

@Composable
fun ListaUsuario(
    usuarios: List<Usuario>,
    usuarioSeleccionado: Usuario?,
    onSelectUsuario: (Usuario) -> Unit
){
    LazyColumn(
        verticalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxWidth()
    ) {

    }
}