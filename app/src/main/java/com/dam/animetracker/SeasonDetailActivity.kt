package com.dam.animetracker

import android.os.Bundle
import android.widget.RatingBar
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import android.view.LayoutInflater

class SeasonDetailActivity : AppCompatActivity() {

    private var seasonId: Int = -1
    private lateinit var adapter: EpisodeAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_season_detail)

        // Obtenemos el ID de la temporada que nos manda AnimeDetailActivity
        seasonId = intent.getIntExtra("SEASON_ID", -1)
        // Buscamos la temporada en el repositorio
        val season = AnimeRepository.getSeasonById(seasonId)

        // Si ocurre un error y no la encuentra, volvemos atrás
        if (season == null) {
            finish()
            return
        }

        // Configuramos la barra superior con el nombre de la temporada
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarSeason)
        toolbar.title = season.name
        toolbar.setNavigationIcon(androidx.appcompat.R.drawable.abc_ic_ab_back_material)
        toolbar.setNavigationOnClickListener {
            finish() // Volver a la pantalla del detalle del anime
        }

        // Buscamos y preparamos el RecyclerView para listar los capítulos
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewEpisodes)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Inicializamos el adaptador de episodios. Al pulsar en un episodio se abre el diálogo de votación
        adapter = EpisodeAdapter(season.episodes) { episode ->
            showRatingDialog(episode)
        }
        recyclerView.adapter = adapter
    }

    // Muestra una ventana emergente (AlertDialog) para puntuar el capítulo con estrellitas
    private fun showRatingDialog(episode: Episode) {
        // Inflamos el diseño visual del diálogo (dialog_rate_episode.xml)
        val dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_rate_episode, null)
        val ratingBar = dialogView.findViewById<RatingBar>(R.id.dialogRatingBar)
        
        // Si el usuario ya había votado antes este episodio, le mostramos su puntuación previa en la barra
        episode.userRating?.let {
            ratingBar.rating = it
        }
        
        // Creamos la ventana de diálogo
        AlertDialog.Builder(this)
            .setTitle("Votar Episodio")
            .setMessage("¿Cuántas estrellas le das a '${episode.name}'?")
            .setView(dialogView) // Le incrustamos el diseño inflado
            .setPositiveButton("Votar") { _, _ ->
                val rating = ratingBar.rating
                if (rating > 0) {
                    // Guardamos el voto en el Repositorio de memoria (acumula la suma de notas e incrementa los votos)
                    AnimeRepository.addVoteToEpisode(episode.id, rating)
                    // Forzamos al adaptador a redibujar los datos para que se vea reflejado el cambio de nota media en pantalla
                    adapter.notifyDataSetChanged()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
