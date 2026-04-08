package com.example.autodrivemanager.viewmodel

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.autodrivemanager.data.car.model.Car
import com.example.autodrivemanager.repository.CarRepository
import kotlinx.coroutines.launch

class CarViewModel(private val context: Context): ViewModel() {
    private val repository = CarRepository(context)

    private val _cars = MutableLiveData<List<Car>>()
    val cars: LiveData<List<Car>> = _cars

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    fun fetchCars() {
        viewModelScope.launch {
            _loading.value = true
            try {
                val response = repository.getCars()
                if (response.isSuccessful) {
                    _cars.value = response.body()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value = false
            }
        }
    }
}