package com.example.autodrivemanager.network

import com.example.autodrivemanager.data.car.model.Car
import com.example.autodrivemanager.data.login.model.LoginRequest
import com.example.autodrivemanager.data.login.model.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<LoginResponse>
    @GET("cars/")
    suspend fun getCars(): Response<List<Car>>
}