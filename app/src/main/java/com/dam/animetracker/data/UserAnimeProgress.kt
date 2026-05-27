package com.dam.animetracker.data

import androidx.room.Entity

@Entity(tableName = "user_anime_progress", primaryKeys = ["userId", "animeId"])
data class UserAnimeProgress(
    val userId: Int,
    val animeId: Int,
    val status: String // "Sin empezar", "Pendiente", "Viendo", "Completado"
)
