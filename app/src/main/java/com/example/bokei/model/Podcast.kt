// Podcast.kt
package com.example.bokei.model

data class Podcast(
    val id: String,
    val title: String,
    val description: String,
    val coverImage: String,
    val author: String,
    val category: String,
    val episodes: List<Episode>,
    val isSubscribed: Boolean,
    val subscriptionCount: Int,
    val userId: String
)
