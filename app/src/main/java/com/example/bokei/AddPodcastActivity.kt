package com.example.bokei

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bokei.api.RetrofitClient
import com.example.bokei.databinding.ActivityAddPodcastBinding
import com.example.bokei.model.Podcast
import com.example.bokei.util.PrefsHelper
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.UUID

class AddPodcastActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPodcastBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPodcastBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val desc = binding.etDescription.text.toString().trim()
            val author = binding.etAuthor.text.toString().trim()
            val category = binding.etCategory.text.toString().trim()
            val coverImage = binding.etCoverImage.text.toString().trim()
            // ✅ 从 SharedPreferences 获取当前用户ID
            val userId = PrefsHelper.getUserId(this)
            if (userId.isNullOrEmpty()) {
                Toast.makeText(this, "请先登录再添加播客", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (title.isEmpty() || author.isEmpty()) {
                Toast.makeText(this, "标题和作者不能为空", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newPodcast = Podcast(
                id = UUID.randomUUID().toString(),
                title = title,
                description = desc,
                coverImage = coverImage,
                author = author,
                category = category,
                episodes = emptyList(),
                subscriptionCount = 0,
                isSubscribed = false,
                userId = userId
            )

            RetrofitClient.instance.createPodcast(newPodcast)
                .enqueue(object : Callback<Podcast> {
                    override fun onResponse(call: Call<Podcast>, response: Response<Podcast>) {
                        if (response.isSuccessful) {
                            Toast.makeText(this@AddPodcastActivity, "添加成功！", Toast.LENGTH_SHORT).show()
                            finish()
                        } else {
                            Toast.makeText(this@AddPodcastActivity, "添加失败: ${response.code()}", Toast.LENGTH_SHORT).show()
                        }
                    }

                    override fun onFailure(call: Call<Podcast>, t: Throwable) {
                        Toast.makeText(this@AddPodcastActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
                    }
                })
        }
    }
}
