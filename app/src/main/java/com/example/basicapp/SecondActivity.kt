package com.example.basicapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val tv = findViewById<TextView>(R.id.textViewGreeting)
        val btnBack = findViewById<Button>(R.id.buttonBack)

        val name = intent.getStringExtra("extra_name") ?: "匿名"
        tv.text = "你好，$name！这是第二个页面。"

        btnBack.setOnClickListener {
            finish()
        }
    }
}
