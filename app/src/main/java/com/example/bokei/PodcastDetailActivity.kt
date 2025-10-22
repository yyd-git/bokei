package com.example.bokei

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.bokei.adapter.MyEpisodeAdapter
import com.example.bokei.api.RetrofitClient
import com.example.bokei.databinding.ActivityPodcastDetailBinding
import com.example.bokei.model.Episode
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.*

class PodcastDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPodcastDetailBinding
    private lateinit var adapter: MyEpisodeAdapter
    private val episodeList = mutableListOf<Episode>()
    private var podcastId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPodcastDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        podcastId = intent.getStringExtra("podcastId")

        adapter = MyEpisodeAdapter(episodeList) { episode ->
            deleteEpisode(episode)
        }

        binding.recyclerViewEpisodes.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewEpisodes.adapter = adapter

        binding.btnAddEpisode.setOnClickListener {
            addEpisodeDialog()
        }

        loadEpisodes()
    }

    private fun loadEpisodes() {
        if (podcastId.isNullOrEmpty()) return
        RetrofitClient.instance.getEpisodesByPodcastId(podcastId!!)
            .enqueue(object : Callback<List<Episode>> {
                override fun onResponse(call: Call<List<Episode>>, response: Response<List<Episode>>) {
                    if (response.isSuccessful) {
                        val list = response.body()
                        if (!list.isNullOrEmpty()) {
                            episodeList.clear()
                            episodeList.addAll(list)
                            adapter.notifyDataSetChanged()
                        }
                    } else {
                        Toast.makeText(this@PodcastDetailActivity, "获取节目失败", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<List<Episode>>, t: Throwable) {
                    Toast.makeText(this@PodcastDetailActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }

    private fun addEpisodeDialog() {
        if (podcastId.isNullOrEmpty()) return

        // 使用 AlertDialog + 自定义布局
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_episode, null)
        val etTitle = dialogView.findViewById<android.widget.EditText>(R.id.etEpisodeTitle)
        val etDesc = dialogView.findViewById<android.widget.EditText>(R.id.etEpisodeDescription)

        AlertDialog.Builder(this)
            .setTitle("添加新节目")
            .setView(dialogView)
            .setPositiveButton("添加") { _, _ ->
                val title = etTitle.text.toString().trim()
                val description = etDesc.text.toString().trim()

                if (title.isEmpty() || description.isEmpty()) {
                    Toast.makeText(this, "标题或描述不能为空", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val newEpisode = Episode(
                    id = UUID.randomUUID().toString(),
                    podcastId = podcastId,
                    title = title,
                    description = description,
                    audioUrl = null,
                    duration = null,
                    publishDate = null,
                    isPlayed = false,
                    playProgress = 0
                )

                RetrofitClient.instance.addEpisode(podcastId!!, newEpisode)
                    .enqueue(object: Callback<Episode> {
                        override fun onResponse(call: Call<Episode>, response: Response<Episode>) {
                            if (response.isSuccessful) {
                                response.body()?.let {
                                    adapter.addEpisode(it)
                                    Toast.makeText(this@PodcastDetailActivity, "添加成功", Toast.LENGTH_SHORT).show()
                                }
                            } else {
                                Toast.makeText(this@PodcastDetailActivity, "添加失败", Toast.LENGTH_SHORT).show()
                            }
                        }

                        override fun onFailure(call: Call<Episode>, t: Throwable) {
                            Toast.makeText(this@PodcastDetailActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
                        }
                    })

            }
            .setNegativeButton("取消", null)
            .show()
    }

    private fun deleteEpisode(episode: Episode) {
        if (podcastId.isNullOrEmpty()) return
        AlertDialog.Builder(this)
            .setTitle("删除节目")
            .setMessage("确定删除《${episode.title}》吗？")
            .setPositiveButton("删除") { _, _ ->
                RetrofitClient.instance.deleteEpisode(podcastId!!, episode.id)
                    .enqueue(object : Callback<Void> {
                        override fun onResponse(call: Call<Void>, response: Response<Void>) {
                            if (response.isSuccessful) {
                                adapter.removeEpisode(episode)
                                Toast.makeText(this@PodcastDetailActivity, "删除成功", Toast.LENGTH_SHORT).show()
                            } else {
                                Toast.makeText(this@PodcastDetailActivity, "删除失败", Toast.LENGTH_SHORT).show()
                            }
                        }

                        override fun onFailure(call: Call<Void>, t: Throwable) {
                            Toast.makeText(this@PodcastDetailActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
                        }
                    })
            }
            .setNegativeButton("取消", null)
            .show()
    }
}
