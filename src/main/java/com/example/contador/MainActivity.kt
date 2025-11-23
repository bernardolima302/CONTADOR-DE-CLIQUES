package com.example.contador

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.content.SharedPreferences

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences
    private var contador = 0

    private lateinit var textViewContador: TextView
    private lateinit var buttonClique: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textViewContador = findViewById(R.id.textViewContador)
        buttonClique = findViewById(R.id.buttonClique)

        prefs = getSharedPreferences("prefs_contador", MODE_PRIVATE)

        // Carregar valor salvo
        contador = prefs.getInt("contador", 0)
        textViewContador.text = contador.toString()

        buttonClique.setOnClickListener {
            contador++
            textViewContador.text = contador.toString()

            prefs.edit().apply {
                putInt("contador", contador)
                apply()
            }
        }
    }
}
