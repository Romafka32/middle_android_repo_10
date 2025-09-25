package ru.yandex.buggyweatherapp.di

import android.content.Context
import android.location.Geocoder
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import ru.yandex.buggyweatherapp.utils.LocationTracker
import java.util.Locale
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface LocationModule {

    @Provides
    @Singleton
    fun provideLocationFusedClient(
        @ApplicationContext ctx: Context
    ): FusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(ctx)

    @Provides
    fun provideGeocoder(
        @ApplicationContext ctx: Context
    ): Geocoder = Geocoder(ctx, Locale.getDefault())

    @Provides
    @Singleton
    fun provideLocationTracker(
        @ApplicationContext ctx: Context
    ): LocationTracker = LocationTracker.getInstance(ctx)

}