package com.example.bokei

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bokei.adapter.EpisodeAdapter
import com.example.bokei.api.RetrofitClient
import com.example.bokei.model.Episode
import com.example.bokei.databinding.ActivityEpisodeListBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class EpisodeListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEpisodeListBinding
    private lateinit var adapter: EpisodeAdapter
    private lateinit var podcastId: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEpisodeListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        podcastId = intent.getStringExtra("podcastId") ?: ""

        adapter = EpisodeAdapter(emptyList()) { episode ->
            val intent = Intent(this, EpisodeDetailActivity::class.java)
            intent.putExtra("podcastId", podcastId)
            intent.putExtra("episodeId", episode.id)
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        loadEpisodes()
    }

    private fun loadEpisodes() {
        RetrofitClient.instance.getEpisodesByPodcastId(podcastId)
            .enqueue(object : Callback<List<Episode>> {
                override fun onResponse(call: Call<List<Episode>>, response: Response<List<Episode>>) {
                    if (response.isSuccessful) {
                        adapter.updateData(response.body() ?: emptyList())
                    } else {
                        Toast.makeText(this@EpisodeListActivity, "加载节目失败", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<List<Episode>>, t: Throwable) {
                    Toast.makeText(this@EpisodeListActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
