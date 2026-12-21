package com.example.practicaretrofit.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.practicaretrofit.R
import com.example.practicaretrofit.domain.model.Libro
import com.example.practicaretrofit.domain.model.Persona
import com.example.practicaretrofit.ui.common.FormularioLibro
import com.example.practicaretrofit.ui.common.RecyclerLibros
import com.example.practicaretrofit.ui.common.RecyclerPersonas
import com.example.practicaretrofit.ui.theme.AppTheme
import com.example.practicaretrofit.ui.theme.primaryDark
import com.example.practicaretrofit.ui.theme.primaryLight
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                MainPantalla()
            }
        }
    }
}

@Composable
fun MainPantalla(
    viewModel: MainViewModel = hiltViewModel(),

    ) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    val snackbarHostState = remember() { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(state.error) {
        state.error?.let { error ->
            scope.launch {
                snackbarHostState.showSnackbar(error)
            }
            viewModel.limpiarError()
        }
    }
    MainPantallaContent(
        state = state,
        snackbarHostState = snackbarHostState,
        onDeletePersona = viewModel::handleDeletePersona,
        onDeleteLibro = viewModel::handleDeleteLibro,
        onSelectPersona = viewModel::handleSelectPersona,
        onSelectLibro = viewModel::handleSelectLibro,
        onChangeLibro = viewModel::handleChangeLibro,
        onAddLibro = viewModel::handleAddLibro,
        onChangeLeido = viewModel::handleChangeLeido,
    )

}

@Composable
fun MainPantallaContent(
    state: MainState,
    snackbarHostState: SnackbarHostState,
    onDeletePersona: () -> Unit,
    onDeleteLibro: (Libro) -> Unit,
    onSelectPersona: (Persona) -> Unit,
    onSelectLibro: (Libro) -> Unit,
    onChangeLibro: (Libro) -> Unit,
    onAddLibro: () -> Unit,
    onChangeLeido: (Libro, Boolean) -> Unit,
) {

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            Row(
                modifier = Modifier
                    .weight(0.1F)
                    .fillMaxWidth()
                    .background(primaryLight),
                verticalAlignment = Alignment.CenterVertically,

                ) {
                Icon(
                    painter = painterResource(id = R.drawable.baseline_school_24),
                    contentDescription = "GestionAlumnosIcon",
                    modifier = Modifier
                        .size(48.dp)
                        .weight(0.25F),
                    tint = Color.White,

                    )
                Text(
                    modifier = Modifier.weight(0.75F),
                    text = "Gestión de alumnos",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
            }
            Column(
                Modifier
                    .fillMaxSize()
                    .weight(0.2F)
            ) {
                Row(
                    modifier = Modifier.weight(0.25F),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.baseline_school_24),
                        contentDescription = "GestionAlumnosIcon",
                        modifier = Modifier
                            .size(32.dp)
                            .weight(0.2F),
                        tint = primaryDark,
                    )
                    Text(
                        modifier = Modifier.weight(0.45F),
                        text = "Personas",
                    )
                    Button(
                        onClick = onDeletePersona,
                        modifier = Modifier.weight(0.35F),
                        contentPadding = PaddingValues.Zero
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                painter = painterResource(id = R.drawable.baseline_school_24),
                                contentDescription = "GestionAlumnosIcon",
                                modifier = Modifier
                                    .size(16.dp)
                                    .weight(0.3F),
                                tint = primaryDark,
                            )
                            Text(
                                modifier = Modifier.weight(0.7F),
                                text = "Borrar persona",
                                fontSize = 12.sp,
                                maxLines = 1,
                            )
                        }
                    }
                }
                Row(
                    Modifier
                        .fillMaxSize()
                        .weight(0.65F)
                ) {
                    RecyclerPersonas(
                        personas = state.personas,
                        personaSeleccionada = state.personaSeleccionada,
                        onSelectPersona = onSelectPersona,
                    )
                }

            }
            Row(
                modifier = Modifier.weight(0.40F),
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row() {

                    }
                    RecyclerLibros(
                        personaSeleccionada = state.personaSeleccionada,
                        libroSeleccionado = state.libroSeleccionado,
                        onSelectLibro = onSelectLibro,
                        onDeleteLibro = onDeleteLibro,
                        onChangeLeido = onChangeLeido
                    )
                }
            }
            //Añadir form
            Row(
                modifier = Modifier.weight(0.4F),
            ) {
                FormularioLibro(
                    state = state,
                    onChangeLibro = onChangeLibro,
                    onAddLibro = onAddLibro,
                )

            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MainPantallaPreview() {
    AppTheme {
        MainPantallaContent(
            state = MainState(
                personas = mutableListOf(
                    Persona(
                        id = 1,
                        nombre = "Lucía",
                        libros = mutableListOf(
                            Libro(
                                titulo = "El nombre del viento",
                                autor = "Patrick Rothfuss",
                                genero = "Fantasía",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        ),
                    ),
                    Persona(
                        id = 2,
                        nombre = "Marco",
                        libros = mutableListOf(
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "El libro del desasosiego",
                                autor = "Fernando Pessoa",
                                genero = "Lírica",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        ),
                    ),
                    Persona(
                        id = 3,
                        nombre = "Sofía",
                        libros = mutableListOf(
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "El libro del desasosiego",
                                autor = "Fernando Pessoa",
                                genero = "Lírica",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        )
                    ),
                    Persona(
                        id = 4,
                        nombre = "Daniel",
                        libros = mutableListOf(
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "El libro del desasosiego",
                                autor = "Fernando Pessoa",
                                genero = "Lírica",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        )
                    ),
                    Persona(
                        id = 5,
                        nombre = "Elena",
                        libros = mutableListOf(
                            Libro(
                                titulo = "Dune",
                                autor = "Frank Herbert",
                                genero = "Ciencia ficción",
                                leido = false,
                            ),
                            Libro(
                                titulo = "El libro del desasosiego",
                                autor = "Fernando Pessoa",
                                genero = "Lírica",
                                leido = true,
                            ),
                            Libro(
                                titulo = "Fundacion",
                                autor = "Isaac Asimov",
                                genero = "Aventura",
                                leido = true,
                            ),
                            Libro(
                                titulo = "El Hobbit",
                                autor = "J.R.R. Tolkien",
                                genero = "Fantasía",
                                leido = false,
                            ),
                            Libro(
                                titulo = "Neuromante",
                                autor = "William Gibson",
                                genero = "Aventura",
                                leido = true,
                            ),
                        ),
                    ),
                ),
                personaSeleccionada = Persona(
                    id = 1,
                    nombre = "Lucía",
                    libros = mutableListOf(
                        Libro(
                            titulo = "El nombre del viento",
                            autor = "Patrick Rothfuss",
                            genero = "Fantasía",
                            leido = true,
                        ),
                        Libro(
                            titulo = "Dune",
                            autor = "Frank Herbert",
                            genero = "Ciencia ficción",
                            leido = false,
                        ),
                        Libro(
                            titulo = "Fundacion",
                            autor = "Isaac Asimov",
                            genero = "Aventura",
                            leido = true,
                        ),
                        Libro(
                            titulo = "El Hobbit",
                            autor = "J.R.R. Tolkien",
                            genero = "Fantasía",
                            leido = false,
                        ),
                        Libro(
                            titulo = "Neuromante",
                            autor = "William Gibson",
                            genero = "Aventura",
                            leido = true,
                        ),
                    ),
                ),
                libroSeleccionado = Libro(
                    titulo = "El nombre del viento",
                    autor = "Patrick Rothfuss",
                    genero = "Fantasía",
                    leido = true,
                ),
            ),
            snackbarHostState = SnackbarHostState(),
            onDeletePersona = { },
            onSelectPersona = { },
            onDeleteLibro = {},
            onSelectLibro = {},
            onAddLibro = {},
            onChangeLibro = {},
            onChangeLeido = {} as (Libro, Boolean) -> Unit,
        )
    }

}