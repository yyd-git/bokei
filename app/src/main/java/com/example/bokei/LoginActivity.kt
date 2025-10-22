package com.example.bokei

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bokei.api.RetrofitClient
import com.example.bokei.databinding.ActivityLoginBinding
import com.example.bokei.util.PrefsHelper
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val username = binding.inputUsername.text.toString().trim()
            val password = binding.inputPassword.text.toString().trim()

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "用户名或密码不能为空", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val body = mapOf("username" to username, "password" to password)

            RetrofitClient.instance.login(body).enqueue(object : Callback<Map<String, String>> {
                override fun onResponse(
                    call: Call<Map<String, String>>,
                    response: Response<Map<String, String>>
                ) {
                    if (response.isSuccessful) {
                        val body = response.body()
                        val msg = body?.get("msg") ?: "登录成功"
                        val userId = body?.get("userId") ?: ""

                        if (userId.isNotEmpty()) {
                            PrefsHelper.saveUserId(this@LoginActivity, userId)
                            //Toast.makeText(this@LoginActivity, "保存的用户ID：$userId", Toast.LENGTH_SHORT).show()
                        }
                        else{
                            Toast.makeText(this@LoginActivity, "没有id", Toast.LENGTH_SHORT).show()
                        }

                        Toast.makeText(this@LoginActivity, msg, Toast.LENGTH_SHORT).show()
                        startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this@LoginActivity, "用户名或密码错误", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<Map<String, String>>, t: Throwable) {
                    Toast.makeText(this@LoginActivity, "网络错误: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }

        binding.btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
