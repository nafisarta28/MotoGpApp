package com.motogp.injection

import android.content.Context
import androidx.room.Room
import com.motogp.data.local.DriverDao
import com.motogp.data.local.DriverDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class RoomModule {
    @Provides
    fun providesDriverDao(driverDatabase: DriverDatabase): DriverDao = driverDatabase.driverDao()

    @Provides
    @Singleton
    fun provideDriverDatabase(@ApplicationContext context: Context): DriverDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            DriverDatabase::class.java,
            "driver_database"
        ).build()
    }
}