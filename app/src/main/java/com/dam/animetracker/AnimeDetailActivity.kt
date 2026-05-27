package com.dam.animetracker

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.dam.animetracker.data.AppDatabase
import com.dam.animetracker.data.UserAnimeProgress
import kotlinx.coroutines.launch

class AnimeDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_anime_detail)

        // Obtenemos el ID del anime enviado desde la pantalla anterior (MainActivity)
        val animeId = intent.getIntExtra("ANIME_ID", -1)
        // Buscamos el objeto anime correspondiente en el catálogo en memoria
        val anime = AnimeRepository.getAnimeById(animeId)

        // Si por algún motivo no encontramos el anime, cerramos la pantalla para evitar fallos
        if (anime == null) {
            finish()
            return
        }

        // Configuración del botón para volver atrás en la barra superior (Toolbar)
        val toolbar = findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener {
            finish() // Cierra la pantalla actual y regresa a la anterior
        }

        // Buscamos los elementos visuales en el layout (activity_anime_detail.xml)
        val tvTitle = findViewById<TextView>(R.id.animeDetailTitle)
        val tvStatus = findViewById<TextView>(R.id.animeDetailStatus)
        val ratingBar = findViewById<RatingBar>(R.id.animeDetailRating)
        val tvVotesCount = findViewById<TextView>(R.id.animeDetailVotesCount)
        val tvSynopsis = findViewById<TextView>(R.id.animeDetailSynopsis)
        val coverImage = findViewById<android.widget.ImageView>(R.id.animeDetailCover)

        // Rellenamos las vistas con los datos del anime
        tvTitle.text = anime.name
        tvStatus.text = "Status: ${anime.status}"
        ratingBar.rating = anime.rating
        tvVotesCount.text = "(${anime.votesCount} votos)"
        tvSynopsis.text = anime.synopsis
        
        // Cargamos la carátula si la tiene
        anime.coverResId?.let {
            coverImage.setImageResource(it)
        }

        // Configuración del desplegable (Spinner) para el estado del progreso ("Viendo", "Completado", etc.)
        val spinnerProgress = findViewById<Spinner>(R.id.animeDetailProgressSpinner)
        
        // Recuperamos el ID del usuario logueado
        val sharedPref = getSharedPreferences("AnimeTrackerPrefs", android.content.Context.MODE_PRIVATE)
        val userId = sharedPref.getInt("LOGGED_IN_USER_ID", -1)

        // Lista de opciones extraídas de los recursos de texto de la app
        val statuses = listOf(
            getString(R.string.viewing_status_not_started),
            getString(R.string.viewing_status_plan_to_watch),
            getString(R.string.viewing_status_watching),
            getString(R.string.viewing_status_completed)
        )
        
        // Preparamos el adaptador para el Spinner usando un diseño simple por defecto de Android
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statuses)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProgress.adapter = adapter

        // Si tenemos un usuario logueado en SharedPreferences, leemos y guardamos su progreso
        if (userId != -1) {
            val db = AppDatabase.getDatabase(this)
            
            // Lanzamos una corrutina para comprobar el estado actual del anime para este usuario en Room
            lifecycleScope.launch {
                val progress = db.userAnimeProgressDao().getProgress(userId, animeId)
                if (progress != null) {
                    // Si ya tenía progreso registrado, buscamos su índice y lo marcamos en el Spinner
                    val pos = statuses.indexOf(progress.status)
                    if (pos >= 0) spinnerProgress.setSelection(pos)
                }
            }

            // Cada vez que el usuario cambie la selección del Spinner, guardamos el nuevo estado en Room
            spinnerProgress.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                    val selectedStatus = statuses[position]
                    lifecycleScope.launch {
                        // Insertamos o actualizamos en la tabla 'user_anime_progress'
                        db.userAnimeProgressDao().insertOrUpdateProgress(
                            UserAnimeProgress(userId, animeId, selectedStatus)
                        )
                    }
                }
                override fun onNothingSelected(parent: AdapterView<*>) {}
            }
        } else {
            // Si por algún error no hay usuario, ocultamos el Spinner de progreso
            spinnerProgress.visibility = View.GONE
            findViewById<TextView>(R.id.animeDetailTitle).rootView.findViewById<TextView>(R.id.animeDetailStatus).rootView.findViewWithTag<View>("ProgressLabel")?.visibility = View.GONE
        }

        // Configuramos la lista de temporadas (RecyclerView) usando el SeasonAdapter
        val rvSeasons = findViewById<RecyclerView>(R.id.recyclerViewSeasons)
        rvSeasons.layoutManager = LinearLayoutManager(this)
        rvSeasons.adapter = SeasonAdapter(anime.seasons) { season ->
            // Al hacer clic en una temporada, abrimos la pantalla de detalle de temporadas
            val intent = Intent(this, SeasonDetailActivity::class.java)
            intent.putExtra("SEASON_ID", season.id)
            startActivity(intent)
        }
    }
}
