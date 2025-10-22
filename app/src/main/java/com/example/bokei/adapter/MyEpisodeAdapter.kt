package com.example.bokei.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.bokei.R
import com.example.bokei.model.Episode

class MyEpisodeAdapter(
    private val list: MutableList<Episode>,
    private val onDelete: (Episode) -> Unit
) : RecyclerView.Adapter<MyEpisodeAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvDescription: TextView = view.findViewById(R.id.tvDescription)
        val btnDelete: Button = view.findViewById(R.id.btnDeleteEpisode)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_episode2, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val episode = list[position]
        holder.tvTitle.text = episode.title
        holder.tvDescription.text = episode.description

        holder.btnDelete.setOnClickListener {
            onDelete(episode)
        }
    }

    fun addEpisode(episode: Episode) {
        list.add(episode)
        notifyItemInserted(list.size - 1)
    }

    fun removeEpisode(episode: Episode) {
        val index = list.indexOf(episode)
        if (index != -1) {
            list.removeAt(index)
            notifyItemRemoved(index)
        }
    }
}
