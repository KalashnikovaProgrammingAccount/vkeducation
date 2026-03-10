package com.example.intentapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textViewReceived = findViewById<TextView>(R.id.textViewReceived)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val receivedText = intent.getStringExtra("EXTRA_TEXT")
        textViewReceived.text = receivedText ?: "Текст не получен"

        btnBack.setOnClickListener {
            finish()
        }
    }
}