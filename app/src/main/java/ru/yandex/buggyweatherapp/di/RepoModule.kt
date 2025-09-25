package ru.yandex.buggyweatherapp.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.android.scopes.ViewModelScoped
import dagger.hilt.components.SingletonComponent
import ru.yandex.buggyweatherapp.repository.LocationRepository
import ru.yandex.buggyweatherapp.repository.LocationRepositoryImpl
import ru.yandex.buggyweatherapp.repository.WeatherRepository
import ru.yandex.buggyweatherapp.repository.WeatherRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
interface RepoModule {

    @ViewModelScoped
    @Binds
    fun bindLocationRepository(impl: LocationRepositoryImpl): LocationRepository

    @ViewModelScoped
    @Binds
    fun bindWeatherRepository(impl: WeatherRepositoryImpl): WeatherRepository
}