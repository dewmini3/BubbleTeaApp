package com.example.bubbleme

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity3 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)
        val getStartedButton: TextView = findViewById(R.id.stext)
        val getStartedButto: Button = findViewById(R.id.button2)


        getStartedButton.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java) // <-- Fixed Intent issue
            startActivity(intent)
        }

        getStartedButto.setOnClickListener {
            val intent = Intent(this, MainActivity4::class.java) // <-- Fixed Intent issue
            startActivity(intent)
        }

    }
}