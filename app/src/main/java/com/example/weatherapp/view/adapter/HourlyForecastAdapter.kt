package com.example.weatherapp.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.weatherapp.R
import com.example.weatherapp.view.item.ItemHourly

class HourlyForecastAdapter(
    private val data: List<ItemHourly>?
) : RecyclerView.Adapter<HourlyForecastAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val temperature: TextView = view.findViewById(R.id.temperature_hourly)
        val iconWeather = view.findViewById<ImageView>(R.id.weather_hourly)
        val time = view.findViewById<TextView>(R.id.each_time_one_hour)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_hourly, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data?.get(position)
        holder.temperature.text = item?.temperature
        holder.iconWeather.setImageResource(item?.weatherIconRes ?: R.drawable.baseline_error_24 )
        holder.time.text = item?.time
    }

    override fun getItemCount(): Int = data?.size ?:0
}
