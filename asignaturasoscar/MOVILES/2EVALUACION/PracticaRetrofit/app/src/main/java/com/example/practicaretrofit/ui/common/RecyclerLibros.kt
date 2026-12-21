package com.example.practicaretrofit.ui.common

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaretrofit.R
import com.example.practicaretrofit.domain.model.Libro
import com.example.practicaretrofit.domain.model.Persona
import com.example.practicaretrofit.ui.theme.primaryDark


@Composable
fun RecyclerLibros(
    personaSeleccionada: Persona?,
    libroSeleccionado: Libro?,
    onSelectLibro: (Libro) -> Unit,
    onDeleteLibro: (Libro) -> Unit,
    onChangeLeido: (Libro, Boolean) -> Unit,
) {
    if (personaSeleccionada != null) {
        Row(){
            Icon(
                painter = painterResource(id = R.drawable.baseline_school_24),
                contentDescription = "GestionAlumnosIcon",
                modifier = Modifier.size(20.dp).weight(0.15F),
                tint = primaryDark,
            )
            Text(
                modifier = Modifier.weight(0.85F),
                text = "Lista de ${personaSeleccionada.nombre}",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
            )
        }
        LazyColumn(
            verticalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier
                .fillMaxWidth()
        ) {
            items(
                items = personaSeleccionada.libros,
                key = { libro -> libro.titulo }
            ) { libro ->

                ItemLibro(
                    libro = libro,
                    isSelected = libro.titulo == libroSeleccionado?.titulo&&libro.autor == libroSeleccionado.autor&&libro.genero == libroSeleccionado.genero,
                    onSelectLibro = onSelectLibro,
                    onDeleteLibro = onDeleteLibro,
                    onChangeLeido = onChangeLeido,
                )
            }
        }
    } else {
        Text("No hay persona seleccionada")
    }
}