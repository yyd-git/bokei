package com.example.bokei

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bokei.adapter.PodcastAdapter
import com.example.bokei.api.RetrofitClient
import com.example.bokei.model.Podcast
import com.example.bokei.databinding.ActivityPodcastListBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class PodcastListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPodcastListBinding
    private lateinit var adapter: PodcastAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPodcastListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = PodcastAdapter(emptyList()) { podcast ->
            val intent = Intent(this, EpisodeListActivity::class.java)
            intent.putExtra("podcastId", podcast.id)
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        loadPodcasts()
    }

    private fun loadPodcasts() {
        RetrofitClient.instance.getAllPodcasts().enqueue(object : Callback<List<Podcast>> {
            override fun onResponse(call: Call<List<Podcast>>, response: Response<List<Podcast>>) {
                if (response.isSuccessful) {
                    val list = response.body() ?: emptyList()
                    adapter.updateData(list)
                } else {
                    Toast.makeText(this@PodcastListActivity, "加载失败", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Podcast>>, t: Throwable) {
                Toast.makeText(this@PodcastListActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
