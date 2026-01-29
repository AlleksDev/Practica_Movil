package com.example.myapplication.features.login.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.myapplication.R
import com.example.myapplication.features.login.presentation.viewmodels.LoginViewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.features.login.domain.useCase.LoginUseCase
import com.example.myapplication.features.login.presentation.viewmodels.LoginViewModelFactory

@Composable
fun LoginScreen(viewModel: LoginViewModel = viewModel(
    factory = LoginViewModelFactory(LoginUseCase())
)) {
    val username by viewModel.username.collectAsStateWithLifecycle()
    val password by viewModel.password.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()

    Column(verticalArrangement = Arrangement.SpaceAround,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()) {
        Surface() {
            Text(text = "LoginScreen")
        }
        Column() {
            Image(painter = painterResource(
                id = R.drawable.frimmet),
                contentDescription = "Logo empresa")
            TextField(
                value = username,
                onValueChange = { it:String -> viewModel.onUsernameChange(it) },
                placeholder = { Text(text = "Username") }
            )
            TextField(
                value = password,
                onValueChange = { it:String -> viewModel.onPasswordChange(it) },
                placeholder = { Text(text = "Username") }
            )

            Spacer(modifier = Modifier.height(10.dp))
            Text(error,
                color = MaterialTheme.colorScheme.onError)
            Button(modifier = Modifier.fillMaxWidth(),
                onClick = {viewModel.onLogin()}
            ) {
                Text("Iniciar sesión")
            }
        }
        Text(text = "Mi empresa SA de CV")
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen()
}