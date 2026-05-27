package com.dam.animetracker

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class SeasonAdapter(
    private val seasons: List<Season>,
    private val onSeasonClick: (Season) -> Unit
) : RecyclerView.Adapter<SeasonAdapter.SeasonViewHolder>() {

    inner class SeasonViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.seasonName)
        val episodes: TextView = view.findViewById(R.id.seasonEpisodes)
        val rating: RatingBar = view.findViewById(R.id.seasonRating)
        val votesCount: TextView = view.findViewById(R.id.seasonVotesCount)

        init {
            view.setOnClickListener {
                if (adapterPosition != RecyclerView.NO_POSITION) {
                    onSeasonClick(seasons[adapterPosition])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeasonViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_season, parent, false)
        return SeasonViewHolder(view)
    }

    override fun onBindViewHolder(holder: SeasonViewHolder, position: Int) {
        val season = seasons[position]
        holder.name.text = season.name
        holder.episodes.text = "${season.episodesCount} Episodios"
        holder.rating.rating = season.rating
        holder.votesCount.text = "(${season.votesCount} votos)"
    }

    override fun getItemCount(): Int = seasons.size
}
