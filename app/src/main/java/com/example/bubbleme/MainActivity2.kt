package com.example.bubbleme

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity


class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        val getStartedButton: Button = findViewById(R.id.button)

        getStartedButton.setOnClickListener {
            val intent = Intent(this, MainActivity3::class.java) // <-- Fixed Intent issue
            startActivity(intent)
        }
    }
}