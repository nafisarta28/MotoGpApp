package com.motogp.data.domain

import com.motogp.data.local.model.DriverEntity

data class Driver(
    var id: Int,
    var avatar: String,
    var number: Int,
    var name: String,
    var team: String,
    var championships: String,
    var biography: String,
    var isFavorite: Boolean,
)

fun DriverEntity.toDriver() = Driver(
    id, avatar, number, name, team, championships, biography, isFavorite
)