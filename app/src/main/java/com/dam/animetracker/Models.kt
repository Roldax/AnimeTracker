package com.dam.animetracker

// Representa a un episodio individual
data class Episode(
    val id: Int,
    val number: Int,
    val name: String,
    var ratingSum: Float, // Suma de todos los puntos de las estrellas que ha votado la gente
    var votesCount: Int,  // Cantidad total de votos recibidos en este episodio
    var userRating: Float? = null // Puntuación que le ha dado el usuario actual logueado
) {
    // Getter dinámico para calcular la nota media de este capítulo (suma de estrellas / número de votos)
    val rating: Float
        get() = if (votesCount > 0) ratingSum / votesCount else 0f
}

// Representa una temporada de un anime, que agrupa una lista de episodios
data class Season(
    val id: Int,
    val name: String,
    val episodes: List<Episode>
) {
    // Devuelve cuántos episodios tiene esta temporada
    val episodesCount: Int get() = episodes.size
    
    // Suma la cantidad total de votos de todos los episodios que componen la temporada
    val votesCount: Int get() = episodes.sumOf { it.votesCount }
    
    // Getter dinámico que calcula la nota media de la temporada haciendo la media matemática
    // de las notas medias individuales de los episodios que hayan recibido votos.
    val rating: Float
        get() {
            val validEpisodes = episodes.filter { it.votesCount > 0 }
            return if (validEpisodes.isNotEmpty()) {
                (validEpisodes.sumOf { it.rating.toDouble() } / validEpisodes.size).toFloat()
            } else {
                0f
            }
        }
}

// Representa un anime completo (contiene la lista de temporadas)
data class Anime(
    val id: Int,
    var name: String,
    var synopsis: String,
    var status: String, // Estado de emisión (ej: "Finalizado", "En emisión")
    var coverResId: Int? = null, // ID de recurso local R.drawable de la carátula
    var seasons: List<Season>
) {
    // Suma los votos recibidos en todas las temporadas del anime
    val votesCount: Int get() = seasons.sumOf { it.votesCount }
    
    // Getter dinámico que calcula la nota media general del anime entero.
    // Para ello junta todos los capítulos de todas las temporadas (flatMap) y hace la media
    // de todos aquellos capítulos que tengan algún voto registrado.
    val rating: Float
        get() {
            val validEpisodes = seasons.flatMap { it.episodes }.filter { it.votesCount > 0 }
            return if (validEpisodes.isNotEmpty()) {
                (validEpisodes.sumOf { it.rating.toDouble() } / validEpisodes.size).toFloat()
            } else {
                0f
            }
        }
}
