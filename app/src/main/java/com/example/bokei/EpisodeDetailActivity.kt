package com.example.bokei

import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import com.example.bokei.api.RetrofitClient
import com.example.bokei.databinding.ActivityEpisodeDetailBinding
import com.example.bokei.model.Episode
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

@OptIn(UnstableApi::class)
class EpisodeDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEpisodeDetailBinding
    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEpisodeDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val podcastId = intent.getStringExtra("podcastId")
        val episodeId = intent.getStringExtra("episodeId")

        if (podcastId.isNullOrEmpty() || episodeId.isNullOrEmpty()) {
            Toast.makeText(this, "参数错误", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        loadEpisode(podcastId, episodeId)
    }

    private fun loadEpisode(podcastId: String, episodeId: String) {
        RetrofitClient.instance.getEpisodeById(podcastId, episodeId)
            .enqueue(object : Callback<Episode> {
                override fun onResponse(call: Call<Episode>, response: Response<Episode>) {
                    if (response.isSuccessful) {
                        val episode = response.body()!!
                        binding.textTitle.text = episode.title
                        binding.textDescription.text = episode.description
                        initPlayer(episode.audioUrl)
                    } else {
                        Toast.makeText(this@EpisodeDetailActivity, "加载失败", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<Episode>, t: Throwable) {
                    Toast.makeText(this@EpisodeDetailActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }

    private fun initPlayer(audioUrl: String?) {
        if (audioUrl.isNullOrEmpty()) return

        player = ExoPlayer.Builder(this).build()
        binding.playerView.player = player

        val mediaItem = MediaItem.fromUri(Uri.parse(audioUrl))
        player?.setMediaItem(mediaItem)
        player?.prepare()
        player?.playWhenReady = false
    }

    override fun onStop() {
        super.onStop()
        player?.release()
        player = null
    }
}
