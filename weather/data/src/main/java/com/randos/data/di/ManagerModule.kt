package com.randos.data.di

import com.randos.data.manager.ContactManagerImpl
import com.randos.data.manager.LocationTrackerImpl
import com.randos.data.manager.OtpReceiverImpl
import com.randos.data.manager.PermissionManagerImpl
import com.randos.domain.manager.ContactManager
import com.randos.domain.manager.LocationTracker
import com.randos.domain.manager.OtpReceiver
import com.randos.domain.manager.PermissionManager
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class ManagerModule {

    @Binds
    abstract fun bindLocationTracker(impl: LocationTrackerImpl): LocationTracker

    @Binds
    abstract fun bindPermissionManager(impl: PermissionManagerImpl): PermissionManager

    @Binds
    abstract fun bindOtpReceiver(impl: OtpReceiverImpl): OtpReceiver

    @Binds
    abstract fun bindContactManager(impl: ContactManagerImpl): ContactManager
}