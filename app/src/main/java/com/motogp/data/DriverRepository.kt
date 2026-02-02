package com.motogp.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.edit
import com.motogp.data.domain.Driver
import com.motogp.data.domain.toDriver
import com.motogp.data.local.DriverDatabase
import com.motogp.data.local.model.toDriverEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import javax.inject.Inject

class DriverRepository @Inject constructor(
    private val driverDatabase: DriverDatabase,
    private val datastore: DataStore<Preferences>
){

    fun getDrivers() : Flow<List<Driver>> {
        return driverDatabase.driverDao().getDrivers().map { drivers ->
            drivers.map { entity ->
                entity.toDriver()
            }
        }
    }

    fun getFavoriteDrivers() : Flow<List<Driver>> {
        return driverDatabase.driverDao().getFavoriteDrivers().map { drivers ->
            drivers.map { entity ->
                entity.toDriver()
            }
        }
    }

    fun getFavoriteDriverById(driverId: Int): Flow<Driver?> {
        return driverDatabase.driverDao().getDriverById(driverId = driverId).map { it?.toDriver() }
    }

    fun getSearch(query: String): Flow<List<Driver>> {
        return driverDatabase.driverDao().getSearch(query).map { drivers ->
            drivers.map { entity ->
                entity.toDriver()
            }
        }
    }

    suspend fun insertDrivers(drivers: List<Driver>) {
        driverDatabase.driverDao().insertDrivers(
            drivers = drivers.map { it.toDriverEntity() }
        )
    }

    suspend fun insertDriver(driver: Driver) {
        driverDatabase.driverDao().insertDriver( driver = driver.toDriverEntity() )
    }

    suspend fun saveFirstimeUser(isFirstime: Boolean){
        datastore.edit { preferences ->
            preferences[FIRSTIME_USER] = isFirstime
        }
    }

    fun getFirstimeuser(): Flow<Boolean?> {
        return datastore.data.map { preferences ->
            preferences[FIRSTIME_USER]
        }
    }

    companion object {
        private val FIRSTIME_USER = booleanPreferencesKey("firstime_user")
    }
}