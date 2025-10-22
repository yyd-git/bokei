package com.example.bokei.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.bokei.model.Episode
import com.example.bokei.databinding.ItemEpisodeBinding

class EpisodeAdapter(
    private var list: List<Episode>,
    private val onClick: (Episode) -> Unit
) : RecyclerView.Adapter<EpisodeAdapter.EpisodeViewHolder>() {

    inner class EpisodeViewHolder(val binding: ItemEpisodeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        val binding = ItemEpisodeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EpisodeViewHolder(binding)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        val episode = list[position]
        holder.binding.textTitle.text = episode.title
        holder.binding.textDesc.text = episode.description
        holder.itemView.setOnClickListener { onClick(episode) }
    }

    fun updateData(newList: List<Episode>) {
        list = newList
        notifyDataSetChanged()
    }
}
