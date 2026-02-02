package com.motogp.injection

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.motogp.data.DriverRepository
import com.motogp.data.local.DriverDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "application")

@Module
@InstallIn(SingletonComponent::class)
class DatastoreModule {

    @Provides
    fun provideDataStorePreferences(@ApplicationContext context: Context): DataStore<Preferences> = context.dataStore

    @Provides
    @Singleton
    fun provideDataStore(driverDatabase: DriverDatabase, dataStore: DataStore<Preferences>) : DriverRepository =
        DriverRepository(driverDatabase = driverDatabase, datastore = dataStore)
}