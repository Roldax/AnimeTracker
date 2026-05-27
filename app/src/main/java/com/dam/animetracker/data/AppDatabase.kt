package com.dam.animetracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// La anotación @Database le dice a Room qué clases son tablas (User y UserAnimeProgress),
// qué versión es (versión 4) y si queremos exportar el esquema a un JSON (lo ponemos en false).
@Database(entities = [User::class, UserAnimeProgress::class], version = 4, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // Definimos las funciones abstractas que devuelven los DAOs para que Room los implemente por debajo.
    abstract fun userDao(): UserDao
    abstract fun userAnimeProgressDao(): UserAnimeProgressDao

    companion object {
        // La anotación @Volatile asegura que cualquier cambio en INSTANCE sea visible para todos los hilos de inmediato.
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // Patrón Singleton para obtener la base de datos.
        // Esto evita abrir varias conexiones a la base de datos a la vez, lo cual consumiría mucha memoria.
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "animetracker_database" // Nombre físico del archivo SQLite en el móvil
                )
                // Registramos un Callback para rellenar datos la primera vez que se cree la base de datos
                .addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                        super.onCreate(db)
                        // Insertamos un usuario administrador por defecto ('admin' con contraseña '1234') usando SQL directo
                        db.execSQL("INSERT INTO users (firstName, lastName, birthYear, email, username, passwordHash) VALUES ('Administrador', 'Root', 2001, 'admin@animetracker.com', 'admin', '1234')")
                    }
                })
                // Si cambiamos el esquema de las tablas (ej. añadimos un campo) y subimos la versión,
                // destruye y recrea la base de datos para evitar que la aplicación se cuelgue al actualizarse.
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
