package com.example.myapplication.features.login.presentation.viewmodels

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.myapplication.features.login.domain.useCase.LoginUseCase

class LoginViewModel(
    private val loginUseCase : LoginUseCase) : ViewModel() {
    private val _username = MutableStateFlow("")
    val username = _username.asStateFlow()


    private val _password = MutableStateFlow("")
    val password = _password.asStateFlow()

    private val _error = MutableStateFlow("")
    val error = _error.asStateFlow()

    fun onUsernameChange(it: String) {
        _username.value = it
    }

    fun onPasswordChange(it: String) {
        _password.value = it
    }

    fun onLogin() {
        loginUseCase
    }
}