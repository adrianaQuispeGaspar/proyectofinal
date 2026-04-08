package com.example.autodrivemanager.network

import android.content.Context
import com.example.autodrivemanager.utils.SessionManager
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor (private val context: Context): Interceptor{
    override fun intercept(chain: Interceptor.Chain): Response {

        val sessionManager = SessionManager(context)
        val token = sessionManager.getToken()

        val request = chain.request().newBuilder()

        // 🔹 Agregar token si existe
        token?.let {
            request.addHeader("Authorization", "Bearer $it")
        }

        val response = chain.proceed(request.build())

        // 🔥 Detectar sesión expirada
        if (response.code == 401) {
            sessionManager.clearSession()
        }

        return response
    }
}