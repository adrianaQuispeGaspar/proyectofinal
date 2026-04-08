package com.example.autodrivemanager.viewmodel

import android.content.Context
import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.autodrivemanager.data.login.model.LoginRequest
import com.example.autodrivemanager.repository.AuthRepository
import kotlinx.coroutines.launch

class LoginViewModel(private val context: Context) : ViewModel() {

    private val repository = AuthRepository(context)

    private val _loginResult = MutableLiveData<Result<String>>()
    val loginResult: LiveData<Result<String>> = _loginResult

    fun login(email: String, password: String) {

        viewModelScope.launch {
            try {
                val response = repository.login(LoginRequest(email, password))

                Log.d("LOGIN_DEBUG", "Code: ${response.code()}")
                Log.d("LOGIN_DEBUG", "Body: ${response.body()}")
                Log.d("LOGIN_DEBUG", "Error: ${response.errorBody()?.string()}")

                if (response.isSuccessful) {
                    val token = response.body()?.token
                    _loginResult.value = Result.success(token ?: "")
                } else {
                    _loginResult.value = Result.failure(Exception("Error login"))
                }

            } catch (e: Exception) {
                e.printStackTrace()
                _loginResult.value = Result.failure(e)
            }
        }
    }
}