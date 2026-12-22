package com.example.esqueletoexamenretrofit.ui.main

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.esqueletoexamenretrofit.ui.commons.DeviceConfiguration
import com.example.esqueletoexamenretrofit.ui.commons.currentDeviceConfiguration
import com.example.practicaretrofit.ui.theme.AppTheme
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
        onChangeUsername = viewModel::handleChangeUsername,
        onChangePassword = viewModel::handleChangePassword,
        login = viewModel::login,
    )
}


@Composable
fun MainPantallaContent(
    state: MainState,
    snackbarHostState: SnackbarHostState,
    onChangeUsername: (String) -> Unit,
    onChangePassword: (String) -> Unit,
    login: () -> Unit,
) {
    when (currentDeviceConfiguration()) {
        DeviceConfiguration.MOBILE_PORTRAIT -> {
            MainPantallaContentMobilePortrait(
                state = state,
                snackbarHostState = snackbarHostState,
                onChangeUsername = onChangeUsername,
                onChangePassword = onChangePassword,
                login = login,
            )
        }

        DeviceConfiguration.MOBILE_LANDSCAPE -> {
            // Diseño horizontal compacto
        }

        DeviceConfiguration.TABLET_PORTRAIT,
        DeviceConfiguration.TABLET_LANDSCAPE,
        DeviceConfiguration.DESKTOP -> {
            // Diseño expandido de varias columnas
        }
    }

}

@Composable
fun MainPantallaContentMobilePortrait(
    state: MainState,
    snackbarHostState: SnackbarHostState,
    onChangeUsername: (String) -> Unit,
    onChangePassword: (String) -> Unit,
    login: () -> Unit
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
                    .weight(0.15F)
                    .fillMaxWidth()
                    .background(primaryLight),
                verticalAlignment = Alignment.CenterVertically,

                ) {
                Text(
                    modifier = Modifier.weight(0.75F),
                    text = "GameLibrary",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                )
            }
            Row(
                modifier = Modifier
                    .weight(0.25F)
            ) {
                Column() {
                    TextField(
                        value = state.username ?: "Username",
                        onValueChange = { onChangeUsername(it) }
                    )

                    TextField(
                        value = state.password ?: "password",
                        onValueChange = { onChangePassword(it) }
                    )
                    Button(
                        onClick = {
                            login()
                        }
                    ) {
                        Text("Login")
                    }

                }

            }
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    AppTheme {
        MainPantallaContent(
            state = MainState(),
            snackbarHostState = SnackbarHostState(),
            onChangeUsername = {},
            onChangePassword = {},
            login = {}
        )
    }
}