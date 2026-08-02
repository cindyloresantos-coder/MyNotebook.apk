package com.mynotebook.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mynotebook.model.LoginRequest
import com.mynotebook.model.User
import com.mynotebook.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val repository = UserRepository()

    fun login(
        username: String,
        password: String,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {

        viewModelScope.launch {

            try {

                val response = repository.login(
                    LoginRequest(username, password)
                )

                if (response.isSuccessful && response.body() != null) {

                    onSuccess(response.body()!!.mensaje)

                } else {

                    onError("Usuario o contraseña incorrectos")

                }

            } catch (e: Exception) {

                onError(e.message ?: "Error de conexión")

            }

        }

    }

    fun register(
        user: User,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) {

        viewModelScope.launch {

            try {

                val response = repository.register(user)

                if (response.isSuccessful) {

                    onSuccess("Usuario registrado correctamente")

                } else {

                    onError("No fue posible registrar el usuario")

                }

            } catch (e: Exception) {

                onError(e.message ?: "Error de conexión")

            }

        }

    }
}

