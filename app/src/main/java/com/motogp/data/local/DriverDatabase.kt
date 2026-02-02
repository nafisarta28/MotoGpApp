package com.motogp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.motogp.data.local.model.DriverEntity

@Database(
    entities = [DriverEntity::class],
    version = 1,
    exportSchema = false
)
abstract class DriverDatabase: RoomDatabase() {

    abstract fun driverDao(): DriverDao
}