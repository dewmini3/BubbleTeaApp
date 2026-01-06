package com.example.bubbleme

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity4 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main4)
        val getStartedButton: ImageView = findViewById(R.id.imageView5)
        val getStartedButto: ImageView = findViewById(R.id.imageView14)



        getStartedButton.setOnClickListener {
            val intent = Intent(this, MainActivity7::class.java) // <-- Fixed Intent issue
            startActivity(intent)
        }


        getStartedButto.setOnClickListener {
            val intent = Intent(this, MainActivity5::class.java) // <-- Fixed Intent issue
            startActivity(intent)
        }

    }
}