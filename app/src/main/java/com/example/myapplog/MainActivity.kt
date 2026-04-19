package com.example.myapplog

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 🔘 Botón continuar
        val btnContinuar = findViewById<MaterialButton>(R.id.btnContinuar)

        btnContinuar.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}