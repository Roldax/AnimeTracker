package com.dam.animetracker

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.imageview.ShapeableImageView

class AnimeHorizontalAdapter(private val animes: List<Anime>) : 
    RecyclerView.Adapter<AnimeHorizontalAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val cover: ShapeableImageView = view.findViewById(R.id.animeCover)
        val title: TextView = view.findViewById(R.id.animeTitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_anime_horizontal, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val anime = animes[position]
        holder.title.text = anime.name
        
        anime.coverResId?.let {
            holder.cover.setImageResource(it)
        } ?: run {
            holder.cover.setImageResource(0)
            holder.cover.setBackgroundColor(android.graphics.Color.LTGRAY)
        }

        holder.itemView.setOnClickListener {
            val intent = Intent(it.context, AnimeDetailActivity::class.java)
            intent.putExtra("ANIME_ID", anime.id)
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount() = animes.size
}
