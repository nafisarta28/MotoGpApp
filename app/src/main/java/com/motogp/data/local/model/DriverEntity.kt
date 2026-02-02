package com.motogp.data.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.motogp.data.domain.Driver

@Entity(tableName = "driver")
data class DriverEntity(
    @PrimaryKey(autoGenerate = false)
    var id: Int,
    var avatar: String,
    var number: Int,
    var name: String,
    var team: String,
    var championships: String,
    var biography: String,
    var isFavorite: Boolean,
)

fun Driver.toDriverEntity() = DriverEntity(
    id, avatar, number, name, team, championships, biography, isFavorite
)