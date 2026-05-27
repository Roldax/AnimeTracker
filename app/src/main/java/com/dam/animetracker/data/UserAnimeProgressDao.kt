package com.dam.animetracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

// DAO para manejar el estado de visionado de los animes por parte del usuario (ej: "Viendo", "Completado").
@Dao
interface UserAnimeProgressDao {
    
    // Si el usuario ya tenía un estado guardado para ese anime, lo sobreescribe (REPLACE).
    // Si no, añade el nuevo registro de progreso.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdateProgress(progress: UserAnimeProgress): Long

    // Obtiene el estado de un anime específico para un usuario concreto.
    @Query("SELECT * FROM user_anime_progress WHERE userId = :userId AND animeId = :animeId LIMIT 1")
    suspend fun getProgress(userId: Int, animeId: Int): UserAnimeProgress?

    // Recupera toda la lista de progresos guardados para un usuario (útil para ver qué animes tiene pendientes, completados, etc.)
    @Query("SELECT * FROM user_anime_progress WHERE userId = :userId")
    suspend fun getAllProgressForUser(userId: Int): List<UserAnimeProgress>
}
