package com.dam.animetracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

// La anotación @Dao (Data Access Object) define los métodos para acceder a la base de datos (SQLite).
@Dao
interface UserDao {
    
    // Inserta un nuevo usuario en la tabla. Si hay conflicto (mismo ID), ignora la inserción.
    // Devuelve el ID generado para el nuevo registro.
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertUser(user: User): Long

    // Actualiza los datos de un usuario existente (se basa en su clave primaria 'id').
    // Devuelve el número de filas modificadas en la base de datos.
    @Update
    suspend fun updateUser(user: User): Int

    // Consulta para buscar un usuario por su nombre de usuario (username).
    // Usada en el Login y para evitar duplicados en el registro.
    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun getUser(username: String): User?
    
    // Cuenta el número total de usuarios registrados en la aplicación.
    @Query("SELECT COUNT(*) FROM users")
    suspend fun getUserCount(): Int

    // Obtiene una lista con todos los usuarios registrados en el sistema (ej. para el panel de administración).
    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<User>
}
