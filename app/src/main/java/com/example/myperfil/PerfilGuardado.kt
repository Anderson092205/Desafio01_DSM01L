package com.example.myperfil

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PerfilGuardado : AppCompatActivity() {

    private val TAG = "AppMiperfil"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perfil_guardado)
        Log.i(TAG, "PerfilGuardado: onCreate")

        // Obtener datos del Intent
        val nombres = intent.getStringExtra("nombres") ?: "No especificado"
        val correo = intent.getStringExtra("correo") ?: "No especificado"
        val telefono = intent.getStringExtra("telefono") ?: "No especificado"
        val fechaNacimiento = intent.getStringExtra("fechaNacimiento") ?: "No especificado"
        val direccion = intent.getStringExtra("direccion") ?: "No especificado"

        Log.i(TAG, "Datos recibidos: Nombres=$nombres, Correo=$correo")

        // Mostrar datos en los TextViews
        findViewById<TextView>(R.id.tvNombres).text = "Nombres: $nombres"
        findViewById<TextView>(R.id.tvCorreo).text = "Correo: $correo"
        findViewById<TextView>(R.id.tvTelefono).text = "Teléfono: $telefono"
        findViewById<TextView>(R.id.tvFechaNacimiento).text = "Fecha de nacimiento: $fechaNacimiento"
        findViewById<TextView>(R.id.tvDireccion).text = "Dirección: $direccion"

        // Botón Regresar al inicio
        val botonRegresarInicio = findViewById<Button>(R.id.btnRegresarInicio)
        botonRegresarInicio.setOnClickListener {
            Log.i(TAG, "PerfilGuardado: Botón 'Regresar al Inicio' presionado (se le da regresar al inicio)")
            // Regresar a MainActivity limpiando la pila
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }

        // Botón Nuevo perfil
        val botonNuevoPerfil = findViewById<Button>(R.id.btnNuevoPerfil)
        botonNuevoPerfil.setOnClickListener {
            Log.i(TAG, "PerfilGuardado: Botón 'Nuevo Perfil' presionado (se le da perfl nuevo)")
            // Regresar a RegistroPerfil
            finish()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.i(TAG, "PerfilGuardado: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.i(TAG, "PerfilGuardado: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.i(TAG, "PerfilGuardado: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.i(TAG, "PerfilGuardado: onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i(TAG, "PerfilGuardado: onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "PerfilGuardado: onDestroy (se le dio vuelta a la pantalla o se cerró)")
    }
}