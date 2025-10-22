package com.example.bokei

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bokei.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 点击跳转到查看博客页面
        binding.btnViewBlog.setOnClickListener {
            Toast.makeText(this, "正在跳转到博客列表", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this@MainActivity, PodcastListActivity::class.java))

        }

        // 点击跳转到添加博客页面（后续再实现）
        binding.btnAddBlog.setOnClickListener {
            // TODO: 后续添加功能
            startActivity(Intent(this@MainActivity, AddPodcastActivity::class.java))
        }

        binding.btnMyBlog.setOnClickListener {
            startActivity(Intent(this, MyPodcastsActivity::class.java))
        }
    }
}
