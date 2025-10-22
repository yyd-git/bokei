package com.example.bokei

import android.content.Intent
import android.os.Bundle
import android.util.Log   // ✅ 加上日志输出
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.bokei.api.RetrofitClient
import com.example.bokei.databinding.ActivityRegisterBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class RegisterActivity : AppCompatActivity() {

    // ViewBinding 自动绑定 layout 中的控件
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // ✅ 绑定布局
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 点击“注册”按钮
        binding.btnRegister.setOnClickListener {
            // 从输入框中获取用户名和密码
            val username = binding.inputUsername.text.toString().trim()
            val password = binding.inputPassword.text.toString().trim()

            // 检查是否为空
            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "用户名或密码不能为空", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ✅ 构造请求体 —— 用 map 发送 JSON 格式 {username:xxx, password:xxx}
            val user = mapOf("username" to username, "password" to password)
            Log.d("RegisterActivity", "准备注册: $user")

            // ✅ 调用后端接口（通过 RetrofitClient）
            RetrofitClient.instance.register(user).enqueue(object : Callback<Map<String, String>> {

                // 成功接收到服务器响应（不代表业务一定成功）
                override fun onResponse(
                    call: Call<Map<String, String>>,
                    response: Response<Map<String, String>>
                ) {
                    Log.d("RegisterActivity", "服务器响应: ${response.code()} ${response.body()}")

                    if (response.isSuccessful) {
                        // 从返回体中取 msg（如果后端有返回）
                        val msg = response.body()?.get("msg") ?: "注册成功"
                        Toast.makeText(this@RegisterActivity, msg, Toast.LENGTH_SHORT).show()

                        // 注册成功 → 跳转到登录页面
                        startActivity(Intent(this@RegisterActivity, LoginActivity::class.java))
                        finish()
                    } else {
                        // 例如 HTTP 409（用户名已存在）、500 等错误
                        Log.e("RegisterActivity", "注册失败: HTTP ${response.code()} ${response.errorBody()?.string()}")
                        Toast.makeText(
                            this@RegisterActivity,
                            "注册失败，用户名可能已存在",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                // 网络层失败（无法连接、超时、主机未响应等）
                override fun onFailure(call: Call<Map<String, String>>, t: Throwable) {
                    Log.e("RegisterActivity", "网络错误", t)
                    Toast.makeText(
                        this@RegisterActivity,
                        "网络错误: ${t.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            })
        }

        // 点击“去登录”按钮
        binding.btnGoLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
