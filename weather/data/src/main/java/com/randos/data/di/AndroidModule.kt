package com.randos.data.di

import android.app.Application
import android.location.LocationManager
import com.randos.data.receiver.SmsBroadcastReceiver
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal object AndroidModule {

    @Provides
    fun provideLocationManager(application: Application): LocationManager {
        return application.getSystemService(Application.LOCATION_SERVICE) as LocationManager
    }

    @Provides
    fun provideMessageBroadcastReceiver(): SmsBroadcastReceiver{
        return SmsBroadcastReceiver()
    }
}