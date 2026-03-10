package com.example.intentapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var editTextInput: EditText
    private lateinit var btnOpenSecond: Button
    private lateinit var btnCall: Button
    private lateinit var btnShare: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextInput = findViewById(R.id.editTextInput)
        btnOpenSecond = findViewById(R.id.btnOpenSecond)
        btnCall = findViewById(R.id.btnCall)
        btnShare = findViewById(R.id.btnShare)

        btnOpenSecond.setOnClickListener {
            val inputText = editTextInput.text.toString()
            if (inputText.isEmpty()) {
                Toast.makeText(this, "Введите текст", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("EXTRA_TEXT", inputText)
            startActivity(intent)
        }

        btnCall.setOnClickListener {
            val phoneNumber = editTextInput.text.toString()
            if (phoneNumber.isEmpty()) {
                Toast.makeText(this, "Введите номер телефона", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val phonePattern = Regex("^[0-9+\\-\\s()]+$")
            if (!phonePattern.matches(phoneNumber)) {
                Toast.makeText(this, "Номер может содержать только цифры, +, -, пробелы и скобки", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val digitsOnly = phoneNumber.replace(Regex("[^0-9]"), "")
            if (digitsOnly.length < 5) {
                Toast.makeText(this, "Слишком короткий номер (минимум 5 цифр)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phoneNumber"))
            startActivity(intent)
        }

        btnShare.setOnClickListener {
            val shareText = editTextInput.text.toString()
            if (shareText.isEmpty()) {
                Toast.makeText(this, "Введите текст для отправки", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, shareText)
            }
            startActivity(Intent.createChooser(intent, "Поделиться через..."))
        }
    }
}