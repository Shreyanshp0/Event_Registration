package com.example.eventregistration

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Event : AppCompatActivity() {
    lateinit var b: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_event)
        b=findViewById(R.id.bt1)
        b.setOnClickListener {
            Toast.makeText(this,"You Are Registered in the event ",Toast.LENGTH_SHORT).show()
        }
    }
}