package com.example.bokei.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.bokei.R
import com.example.bokei.model.Podcast

class MyPodcastsAdapter(
    private val list: List<Podcast>,
    private val onItemClick: (Podcast) -> Unit
) : RecyclerView.Adapter<MyPodcastsAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgCover: ImageView = view.findViewById(R.id.imgCover)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvAuthor: TextView = view.findViewById(R.id.tvAuthor)
        val tvCategory: TextView = view.findViewById(R.id.tvCategory)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_podcast2, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val podcast = list[position]
        holder.tvTitle.text = podcast.title
        holder.tvAuthor.text = "作者: ${podcast.author}"
        holder.tvCategory.text = "分类: ${podcast.category}"

        // 使用 Glide 加载封面图片
        Glide.with(holder.itemView.context)
            .load(podcast.coverImage)
            .placeholder(R.drawable.ic_launcher_background)
            .into(holder.imgCover)

        holder.itemView.setOnClickListener { onItemClick(podcast) }
    }
}
