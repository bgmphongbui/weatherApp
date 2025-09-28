package com.example.weatherapp.service

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.weatherapp.di.WeatherRepositoryInstance

class WeatherUpdateWorker(
    context: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(context, workerParams) {
    init {
        Log.d("PhongLH15 check update workder","Work started")
    }

    override suspend fun doWork(): Result {
        val location = inputData.getString("location") ?: return Result.failure()

        try {
            val repository = WeatherRepositoryInstance.provideRepository(applicationContext)
            repository.fetchWeather(location)
            Log.d("PhongLH15", "Weather fetched in Worker")
        } catch (e: Exception) {
            e.printStackTrace()
            Log.e("PhongLH15 error service", "error service: ${e.message}")
            return Result.failure()
        }

        return Result.success()
    }
}
