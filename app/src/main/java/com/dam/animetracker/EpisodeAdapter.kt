package com.dam.animetracker

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EpisodeAdapter(
    private val episodes: List<Episode>,
    private val onEpisodeClick: (Episode) -> Unit
) : RecyclerView.Adapter<EpisodeAdapter.EpisodeViewHolder>() {

    inner class EpisodeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val number: TextView = view.findViewById(R.id.episodeNumber)
        val name: TextView = view.findViewById(R.id.episodeName)
        val rating: RatingBar = view.findViewById(R.id.episodeRating)
        val votesCount: TextView = view.findViewById(R.id.episodeVotesCount)
        
        init {
            view.setOnClickListener {
                if (adapterPosition != RecyclerView.NO_POSITION) {
                    onEpisodeClick(episodes[adapterPosition])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_episode, parent, false)
        return EpisodeViewHolder(view)
    }

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        val episode = episodes[position]
        holder.number.text = "${episode.number}."
        holder.name.text = episode.name
        holder.rating.rating = episode.rating
        holder.votesCount.text = "(${episode.votesCount} votos)"
    }

    override fun getItemCount(): Int = episodes.size
}
