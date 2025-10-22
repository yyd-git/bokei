package com.example.bokei.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bokei.model.Podcast
import com.example.bokei.databinding.ItemPodcastBinding

class PodcastAdapter(
    private var list: List<Podcast>,
    private val onClick: (Podcast) -> Unit
) : RecyclerView.Adapter<PodcastAdapter.PodcastViewHolder>() {

    inner class PodcastViewHolder(val binding: ItemPodcastBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PodcastViewHolder {
        val binding = ItemPodcastBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PodcastViewHolder(binding)
    }

    override fun getItemCount() = list.size

    override fun onBindViewHolder(holder: PodcastViewHolder, position: Int) {
        val podcast = list[position]
        holder.binding.textTitle.text = podcast.title
        holder.binding.textDescription.text = podcast.description
        Glide.with(holder.itemView.context)
            .load(podcast.coverImage)
            .into(holder.binding.imageCover)

        holder.itemView.setOnClickListener { onClick(podcast) }
    }

    fun updateData(newList: List<Podcast>) {
        list = newList
        notifyDataSetChanged()
    }
}
