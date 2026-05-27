package com.dam.animetracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val firstName: String,
    val lastName: String,
    val birthYear: Int,
    val email: String,
    val username: String,
    val passwordHash: String
)
