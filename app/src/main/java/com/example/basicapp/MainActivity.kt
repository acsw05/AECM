package com.example.basicapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editName = findViewById<EditText>(R.id.editTextName)
        val btnGo = findViewById<Button>(R.id.buttonGo)

        btnGo.setOnClickListener {
            val name = editName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(this, "请输入姓名", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            // 演示 Toast
            Toast.makeText(this, "欢迎, $name", Toast.LENGTH_SHORT).show()
            // 跳转并传递数据
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("extra_name", name)
            startActivity(intent)
        }
    }
}
