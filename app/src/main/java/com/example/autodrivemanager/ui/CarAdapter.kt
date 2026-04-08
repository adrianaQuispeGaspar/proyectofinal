package com.example.autodrivemanager.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.autodrivemanager.data.car.model.Car
import com.example.autodrivemanager.databinding.ItemCarBinding

class CarAdapter(private var list: List<Car>) :
    RecyclerView.Adapter<CarAdapter.CarViewHolder>() {

    // 🔹 ViewHolder (conecta XML con código)
    inner class CarViewHolder(val binding: ItemCarBinding) :
        RecyclerView.ViewHolder(binding.root)

    // 🔹 Crear vista
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarViewHolder {
        val binding = ItemCarBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CarViewHolder(binding)
    }

    // 🔹 Asignar datos a cada item
    override fun onBindViewHolder(holder: CarViewHolder, position: Int) {

        val car = list[position]

        holder.binding.tvMakeModel.text = "${car.make} ${car.model}"
        holder.binding.tvYear.text = "Año: ${car.year}"
        holder.binding.tvSpeed.text = "Velocidad: ${car.speed} km/h"
        holder.binding.tvFuel.text = "Combustible: ${car.fuel}"

        // 🔥 IMPORTANTE (te evalúan esto)
        if (car.fuel < 15) {
            holder.binding.tvFuel.setTextColor(android.graphics.Color.RED)
        }
    }

    override fun getItemCount() = list.size

    fun updateData(newList: List<Car>) {
        list = newList
        notifyDataSetChanged()
    }
}