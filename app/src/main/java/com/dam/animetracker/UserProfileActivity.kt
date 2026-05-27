package com.dam.animetracker

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dam.animetracker.data.AppDatabase
import com.dam.animetracker.data.User
import kotlinx.coroutines.launch

class UserProfileActivity : AppCompatActivity() {

    private lateinit var currentUser: User
    private val db by lazy { AppDatabase.getDatabase(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_user_profile)

        val toolbar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbarProfile)
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener { finish() }

        val editFirstName = findViewById<EditText>(R.id.editFirstName)
        val editLastName = findViewById<EditText>(R.id.editLastName)
        val editEmail = findViewById<EditText>(R.id.editEmail)
        val btnSave = findViewById<Button>(R.id.btnSaveChanges)

        val rvViendo = findViewById<RecyclerView>(R.id.rvViendo)
        val rvPendiente = findViewById<RecyclerView>(R.id.rvPendiente)
        val rvCompletado = findViewById<RecyclerView>(R.id.rvCompletado)

        val layoutViendo = findViewById<View>(R.id.layoutViendo)
        val layoutPendiente = findViewById<View>(R.id.layoutPendiente)
        val layoutCompletado = findViewById<View>(R.id.layoutCompletado)

        val sharedPref = getSharedPreferences("AnimeTrackerPrefs", Context.MODE_PRIVATE)
        val userId = sharedPref.getInt("LOGGED_IN_USER_ID", -1)
        val username = sharedPref.getString("LOGGED_IN_USER", "") ?: ""

        if (userId == -1) {
            finish()
            return
        }

        // Lanzamos una corrutina para hacer las operaciones de lectura en la base de datos Room
        lifecycleScope.launch {
            // 1. Cargamos los datos personales del usuario desde la tabla 'users'
            val user = db.userDao().getUser(username)
            if (user != null) {
                currentUser = user
                editFirstName.setText(user.firstName)
                editLastName.setText(user.lastName)
                editEmail.setText(user.email)
            }

            // 2. Cargamos todos los registros de seguimiento del usuario desde Room ('user_anime_progress')
            val progresses = db.userAnimeProgressDao().getAllProgressForUser(userId)
            // Obtenemos el catálogo general completo de animes en memoria
            val allAnimes = AnimeRepository.animes

            // Creamos tres listas vacías para clasificar los animes según su estado
            val viendoList = mutableListOf<Anime>()
            val pendienteList = mutableListOf<Anime>()
            val completadoList = mutableListOf<Anime>()

            // Recorremos cada registro de progreso del usuario
            for (progress in progresses) {
                // Buscamos el anime correspondiente al ID del progreso dentro de nuestro catálogo en memoria
                val anime = allAnimes.find { it.id == progress.animeId }
                if (anime != null) {
                    // Según el estado guardado, añadimos el anime a su lista correspondiente
                    when (progress.status) {
                        getString(R.string.viewing_status_watching) -> viendoList.add(anime)      // "Viendo"
                        getString(R.string.viewing_status_plan_to_watch) -> pendienteList.add(anime) // "Pendiente"
                        getString(R.string.viewing_status_completed) -> completadoList.add(anime)  // "Completado"
                    }
                }
            }

            // 3. Inicializamos los RecyclerViews de la pantalla pasando cada lista a su carrusel correspondiente
            setupRecyclerView(rvViendo, viendoList, layoutViendo)
            setupRecyclerView(rvPendiente, pendienteList, layoutPendiente)
            setupRecyclerView(rvCompletado, completadoList, layoutCompletado)
        }

        // Lógica para guardar las modificaciones del perfil del usuario
        btnSave.setOnClickListener {
            val newFirst = editFirstName.text.toString().trim()
            val newLast = editLastName.text.toString().trim()
            val newEmail = editEmail.text.toString().trim()

            if (newFirst.isEmpty() || newLast.isEmpty() || newEmail.isEmpty()) {
                Toast.makeText(this, "Por favor rellena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                // Hacemos una copia del objeto usuario actual cambiando los datos modificados
                val updatedUser = currentUser.copy(
                    firstName = newFirst,
                    lastName = newLast,
                    email = newEmail
                )
                // Actualizamos el usuario en la tabla 'users' de la base de datos de Room
                db.userDao().updateUser(updatedUser)
                Toast.makeText(this@UserProfileActivity, "Cambios guardados", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // Función auxiliar para configurar y rellenar un RecyclerView horizontal
    private fun setupRecyclerView(rv: RecyclerView, list: List<Anime>, layout: View) {
        // Si la lista de animes tiene elementos, mostramos la sección y cargamos los datos
        if (list.isNotEmpty()) {
            layout.visibility = View.VISIBLE
            // Configuramos el LinearLayoutManager en orientación HORIZONTAL para deslizar a los lados
            rv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
            // Le asignamos el AnimeHorizontalAdapter para mostrar los elementos de forma compacta
            rv.adapter = AnimeHorizontalAdapter(list)
        } else {
            // Si el usuario no tiene ningún anime en este estado, ocultamos toda la sección visual en el perfil
            layout.visibility = View.GONE
        }
    }
}
