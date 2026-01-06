package com.example.bubbleme

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity5 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main5)
        val getStartedButton: ImageView = findViewById(R.id.imageView5)

        getStartedButton.setOnClickListener {
            val intent = Intent(this, MainActivity6::class.java) // <-- Fixed Intent issue
            startActivity(intent)
        }
    }
}