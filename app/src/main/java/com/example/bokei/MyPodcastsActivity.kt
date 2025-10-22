package com.example.bokei

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bokei.adapter.MyPodcastsAdapter
import com.example.bokei.api.RetrofitClient
import com.example.bokei.databinding.ActivityMyPodcastsBinding
import com.example.bokei.model.Podcast
import com.example.bokei.util.PrefsHelper
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MyPodcastsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMyPodcastsBinding
    private lateinit var adapter: MyPodcastsAdapter
    private val podcastList = mutableListOf<Podcast>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyPodcastsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = MyPodcastsAdapter(podcastList) { podcast ->
            val intent = Intent(this, PodcastDetailActivity::class.java)
            intent.putExtra("podcastId", podcast.id)
            startActivity(intent)
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        loadMyPodcasts()
    }

    private fun loadMyPodcasts() {
        val userId = PrefsHelper.getUserId(this)
        if (userId.isNullOrEmpty()) {
            Toast.makeText(this, "未登录或用户ID为空", Toast.LENGTH_SHORT).show()
            return
        }

        RetrofitClient.instance.getPodcastsByUserId(userId)
            .enqueue(object : Callback<List<Podcast>> {
                override fun onResponse(call: Call<List<Podcast>>, response: Response<List<Podcast>>) {
                    if (response.isSuccessful) {
                        val list = response.body()
                        if (list.isNullOrEmpty()) {
                            Toast.makeText(this@MyPodcastsActivity, "您还没有创建播客", Toast.LENGTH_SHORT).show()
                        } else {
                            podcastList.clear()
                            podcastList.addAll(list)
                            adapter.notifyDataSetChanged()
                        }
                    } else {
                        Toast.makeText(this@MyPodcastsActivity, "获取播客失败: ${response.code()}", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<List<Podcast>>, t: Throwable) {
                    Toast.makeText(this@MyPodcastsActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }
}
