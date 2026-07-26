package com.example.myperfil

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {


    private val TAG = "AppMiperfil"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        Log.i(TAG, "MainActivity: onCreate (se carga la aplicación)")

        val btnIniciar = findViewById<Button>(R.id.btnIniciar)

        btnIniciar.setOnClickListener {
            Log.i(TAG, "MainActivity: Botón 'Iniciar' presionado")
            val intent = Intent(this, RegistroPerfil::class.java)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.i(TAG, "MainActivity: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.i(TAG, "MainActivity: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.i(TAG, "MainActivity: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.i(TAG, "MainActivity: onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i(TAG, "MainActivity: onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "MainActivity: onDestroy (se le dio vuelta a la pantalla o se cerró)")
    }
}