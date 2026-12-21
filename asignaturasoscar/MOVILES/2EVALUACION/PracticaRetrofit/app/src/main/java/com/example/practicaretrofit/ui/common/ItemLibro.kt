package com.example.practicaretrofit.ui.common

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicaretrofit.R
import com.example.practicaretrofit.domain.model.Libro
import com.example.practicaretrofit.ui.theme.errorLight
import com.example.practicaretrofit.ui.theme.onPrimaryDark
import com.example.practicaretrofit.ui.theme.onPrimaryLight
import com.example.practicaretrofit.ui.theme.onSecondaryDark
import com.example.practicaretrofit.ui.theme.primaryDark
import com.example.practicaretrofit.ui.theme.primaryLight
import com.example.practicaretrofit.ui.theme.secondaryDark
import com.example.practicaretrofit.ui.theme.secondaryLight


@Composable
fun ItemLibro(
    libro: Libro,
    isSelected: Boolean,
    onSelectLibro: (Libro) -> Unit,
    onDeleteLibro: (Libro) -> Unit,
    onChangeLeido: (Libro, Boolean) -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onSelectLibro(libro)
            },

        colors = CardColors(
            containerColor = if (isSelected) {
                secondaryLight
            } else {
                primaryLight
            },
            contentColor = onPrimaryLight,
            disabledContentColor = primaryLight,
            disabledContainerColor = primaryLight,
        ),


        ) {
        Column(Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { Unit },
                    shape = CircleShape,
                    modifier = Modifier.weight(0.2F)

                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_school_24),
                        contentDescription = "Libro",
                        modifier = Modifier.size(32.dp),
                        tint = Color.White,

                        )
                }
                Column(Modifier.weight(0.6F)) {
                    Text(
                        text = libro.titulo,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        libro.autor,

                        )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Card(
                            modifier = Modifier.weight(0.3F),
                            colors = CardColors(
                                containerColor = if (libro.leido) {
                                    primaryDark
                                } else {
                                    secondaryDark
                                },
                                contentColor = if (libro.leido) {
                                    onPrimaryDark
                                } else {
                                    onSecondaryDark
                                },
                                disabledContentColor = onSecondaryDark,
                                disabledContainerColor = onSecondaryDark,

                                ),
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {

                                Checkbox(
                                    modifier = Modifier.weight(0.3F),
                                    checked = libro.leido,
                                    onCheckedChange = {onChangeLeido(libro, it)}
                                )

                                Text(
                                    modifier = Modifier.weight(0.6F),
                                    text =
                                        if (libro.leido) {
                                            "Leído"
                                        } else {
                                            "No leído"
                                        },
                                    fontSize = 10.sp,
                                )

                            }
                        }
                        Text(
                            modifier = Modifier.weight(0.6F),
                            text = " | " + libro.genero,
                        )
                    }
                }
                Column(modifier = Modifier
                    .fillMaxSize()
                    .weight(0.25F)) {
                    if (isSelected) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = R.drawable.baseline_school_24),
                                contentDescription = "GestionAlumnosIcon",
                                modifier = Modifier.weight(0.25F),
                                tint = Color.White,
                            )


                            IconButton(
                                onClick = { onDeleteLibro(libro) },
                            ){
                                Icon(
                                    painter = painterResource(id = R.drawable.baseline_school_24),
                                    contentDescription = "GestionAlumnosIcon",
                                    modifier = Modifier.weight(0.25F),
                                    tint = errorLight,
                                )
                            }

                        }

                    }

                }

            }

        }
    }
}