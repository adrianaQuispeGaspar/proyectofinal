package com.example.autodrivemanager.repository

import android.content.Context
import com.example.autodrivemanager.network.RetrofitClient

class CarRepository(context: Context) {
    private val api = RetrofitClient.getApi(context)

    suspend fun getCars() = api.getCars()
}