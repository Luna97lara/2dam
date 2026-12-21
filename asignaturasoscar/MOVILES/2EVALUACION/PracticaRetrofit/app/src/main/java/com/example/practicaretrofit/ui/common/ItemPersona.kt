package com.example.practicaretrofit.ui.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaretrofit.domain.model.Persona
import com.example.practicaretrofit.ui.theme.primaryDark
import com.example.practicaretrofit.ui.theme.primaryLight


@Composable
fun ItemPersona(
    persona: Persona,
    personaIsSeleccionada: Boolean,
    onSelectPersona: (Persona) -> Unit
) {

    Card(
        border = if (personaIsSeleccionada) {
            BorderStroke(2.dp, primaryLight)
        } else {
            BorderStroke(2.dp, primaryDark)
        },
        onClick = { onSelectPersona(persona) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
        ) {
            Button(
                onClick = { Unit },
                shape = CircleShape,
                modifier = Modifier
                    .size(48.dp)
                    .weight(0.5F)
            ) {
                Text(
                    text = persona.nombre[0].toString(),
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
            }
            Text(
                text = persona.nombre,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(0.25F)
            )

            Text(
                text = "${persona.libros.size} libros",
                fontSize = 12.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(0.25F)
            )
        }
    }
}