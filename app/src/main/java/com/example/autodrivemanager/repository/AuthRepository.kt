package com.example.autodrivemanager.repository

import android.content.Context
import com.example.autodrivemanager.data.login.model.LoginRequest
import com.example.autodrivemanager.data.login.model.LoginResponse
import com.example.autodrivemanager.network.RetrofitClient
import retrofit2.Response

class AuthRepository(private val context: Context){
    private val api = RetrofitClient.getApi(context)
    suspend fun login(request: LoginRequest) =
        api.login(request)
}