package com.example.practicaretrofit.ui.common

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaretrofit.R
import com.example.practicaretrofit.domain.model.Libro
import com.example.practicaretrofit.ui.main.MainState
import com.example.practicaretrofit.ui.theme.errorLight
import com.example.practicaretrofit.ui.theme.primaryDark


@Composable
fun FormularioLibro(
    state: MainState,
    onChangeLibro: (Libro) -> Unit,
    onAddLibro: () -> Unit,
) {
    Column() {
        Row(
            modifier = Modifier.weight(0.15F),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.baseline_school_24),
                contentDescription = "GestionAlumnosIcon",
                modifier = Modifier
                    .size(48.dp)
                    .weight(0.25F),
                tint = errorLight,

                )
            Text(
                modifier = Modifier.weight(0.75F),
                text = "Añadir un libro",
                fontWeight = FontWeight.Bold,
                color = primaryDark
            )
        }
        Row(Modifier.weight(0.23F)) {
            Column(modifier = Modifier
                .weight(0.5F)
                .padding(horizontal = 12.dp)) {
                Row() {
                    Text("Titulo del libro")
                }
                Row() {
                    TextField(
                        value = state.libro.titulo,
                        onValueChange = { titulo: String -> onChangeLibro(state.libro.copy(titulo = titulo)) },
                        textStyle = TextStyle(fontSize = 16.sp),
                    )
                }
            }
            Column(modifier = Modifier
                .weight(0.5F)
                .padding(horizontal = 12.dp)) {
                Row() {
                    Text("Autor")
                }
                Row() {
                    TextField(
                        value = state.libro.autor,
                        onValueChange = { autor: String ->
                            onChangeLibro(
                                state.libro.copy(
                                    autor = autor
                                )
                            )
                        },
                        textStyle = TextStyle(fontSize = 16.sp),

                        )
                }
            }
        }

        Row(
            Modifier.weight(0.3F),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(Modifier.weight(0.25F)) {
                Checkbox(
                    checked = state.libro.leido,
                    onCheckedChange = { checked: Boolean -> onChangeLibro(state.libro.copy(leido = checked)) },

                    )
                Text(
                    text = "¿Lo has leído?",
                    modifier = Modifier.weight(0.3F),
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold

                )
            }
            Row(
                Modifier.weight(0.8F),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Género: ",
                    modifier = Modifier.weight(0.2F),
                    fontSize = 12.sp
                )

                RadioButton(
                    modifier = Modifier.weight(0.1F),
                    selected = state.libro.genero == "Fantasía",
                    onClick = { onChangeLibro(state.libro.copy(genero = "Fantasía")) },
                )
                Text(
                    text = "Fantasía  ",
                    modifier = Modifier.weight(0.2F),
                    fontSize = 12.sp
                )
                RadioButton(
                    modifier = Modifier.weight(0.1F),
                    selected = state.libro.genero == "Ciencia ficción",
                    onClick = { onChangeLibro(state.libro.copy(genero = "Ciencia ficción")) },
                )
                Text(
                    text = "Ciencia ficción  ",
                    modifier = Modifier.weight(0.2F),
                    fontSize = 12.sp
                )

                RadioButton(
                    modifier = Modifier.weight(0.1F),
                    selected = state.libro.genero == "Aventura",
                    onClick = { onChangeLibro(state.libro.copy(genero = "Aventura")) },
                )
                Text(
                    text = "Aventura  ",
                    modifier = Modifier.weight(0.2F),
                    fontSize = 12.sp
                )


            }
        }

        Row(
            modifier = Modifier
                .padding(vertical = 16.dp)
                .weight(0.25F),
        ) {
            Row(Modifier.weight(0.65F)) { }
            Button(
                modifier = Modifier.weight(0.3F),
                onClick = {
                    onAddLibro()
                }
            ) {
                Text("Añadir un libro")
            }
            Row(Modifier.weight(0.05F)) { }
        }

    }
}