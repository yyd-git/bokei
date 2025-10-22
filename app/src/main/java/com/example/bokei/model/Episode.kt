// Episode.kt
package com.example.bokei.model

data class Episode(
    val id: String,
    val podcastId: String?,
    val title: String,
    val description: String,
    val audioUrl: String?,
    val duration: String?,
    val publishDate: String?,
    val isPlayed: Boolean,
    val playProgress: Int
)
