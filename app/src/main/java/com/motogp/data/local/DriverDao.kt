package com.motogp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.motogp.data.local.model.DriverEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DriverDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDriver(driver: DriverEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDrivers(drivers: List<DriverEntity>)

    @Query("SELECT * FROM driver WHERE id = :driverId LIMIT 1")
    fun getDriverById(driverId: Int) : Flow<DriverEntity?>

    @Query("SELECT * FROM driver WHERE isFavorite = 1")
    fun getFavoriteDrivers(): Flow<List<DriverEntity>>

    @Query("SELECT * FROM driver")
    fun getDrivers(): Flow<List<DriverEntity>>

    @Query("SELECT * FROM driver WHERE name like '%' || :query || '%' ")
    fun getSearch(query: String): Flow<List<DriverEntity>>
}