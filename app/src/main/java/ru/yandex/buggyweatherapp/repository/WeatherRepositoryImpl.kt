package ru.yandex.buggyweatherapp.repository

import android.util.Log
import ru.yandex.buggyweatherapp.api.WeatherApiService
import ru.yandex.buggyweatherapp.di.WeatherApiKey
import ru.yandex.buggyweatherapp.model.Location
import ru.yandex.buggyweatherapp.model.WeatherData
import kotlin.coroutines.cancellation.CancellationException
import javax.inject.Inject

private const val TAG = "WeatherRepository"

class WeatherRepositoryImpl @Inject constructor(
    @WeatherApiKey private val apiKey: String,
    private val weatherApi: WeatherApiService
) : WeatherRepository {

    override suspend fun getWeatherData(
        location: Location
    ): WeatherData {
        try {
            val response = weatherApi.getCurrentWeather(
                latitude = location.latitude,
                longitude = location.longitude,
                apiKey = apiKey
            )
            return response.toDomain()
        } catch (cancellationException: CancellationException) {
            throw cancellationException
        } catch (exception: Exception) {
            Log.e(TAG, "Error fetching weather data", exception)
            throw exception
        }
    }

    override suspend fun getWeatherByCity(
        cityName: String
    ): WeatherData {
        try {
            val response = weatherApi.getWeatherByCity(
                cityName = cityName,
                apiKey = apiKey
            )

            return response.toDomain()
        } catch (cancellationException: CancellationException) {
            throw cancellationException
        } catch (exception: Exception) {
            Log.e(TAG, "Error fetching weather by city", exception)
            throw exception
        }
    }
}
