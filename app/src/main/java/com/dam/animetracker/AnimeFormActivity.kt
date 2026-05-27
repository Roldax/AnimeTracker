package com.dam.animetracker

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class AnimeFormActivity : AppCompatActivity() {

    private var animeId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_anime_form)

        val titleEditText = findViewById<TextInputEditText>(R.id.titleEditText)
        val synopsisEditText = findViewById<TextInputEditText>(R.id.synopsisEditText)
        val statusEditText = findViewById<TextInputEditText>(R.id.statusEditText)
        val saveButton = findViewById<Button>(R.id.saveButton)

        animeId = intent.getIntExtra("ANIME_ID", -1)

        if (animeId != -1) {
            // Edit mode
            val anime = AnimeRepository.animes.find { it.id == animeId }
            if (anime != null) {
                titleEditText.setText(anime.name)
                synopsisEditText.setText(anime.synopsis)
                statusEditText.setText(anime.status)
                saveButton.text = "Update Anime"
            } else {
                finish()
            }
        }

        saveButton.setOnClickListener {
            val title = titleEditText.text.toString().trim()
            val synopsis = synopsisEditText.text.toString().trim()
            val status = statusEditText.text.toString().trim()

            if (title.isEmpty() || synopsis.isEmpty() || status.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (animeId != -1) {
                // Update
                val anime = AnimeRepository.animes.find { it.id == animeId }
                anime?.apply {
                    this.name = title
                    this.synopsis = synopsis
                    this.status = status
                }
                Toast.makeText(this, "Anime updated", Toast.LENGTH_SHORT).show()
            } else {
                // Create
                val newId = (AnimeRepository.animes.maxOfOrNull { it.id } ?: 0) + 1
                val newAnime = Anime(
                    id = newId,
                    name = title,
                    synopsis = synopsis,
                    status = status,
                    coverResId = null, // No cover by default for manual adds
                    seasons = emptyList() // Empty seasons for now
                )
                AnimeRepository.animes.add(newAnime)
                Toast.makeText(this, "Anime added", Toast.LENGTH_SHORT).show()
            }

            finish() // Termina
        }
    }
}
