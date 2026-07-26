package com.example.myperfil

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import java.text.SimpleDateFormat
import java.util.Locale

class RegistroPerfil : AppCompatActivity() {

    private val TAG = "AppMiperfil"
    private lateinit var textoEstadoCamara: TextView

    // Contrato para pedir permiso de cámara
    private val solicitudPermisoCamara = registerForActivityResult(ActivityResultContracts.RequestPermission()) { concedido ->
        if (concedido) {
            textoEstadoCamara.text = "El usuario concedió el permiso para la cámara"
            textoEstadoCamara.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))
            Log.i(TAG, "RegistroPerfil: Permiso de cámara concedido (se le da permiso a la cámara de tomar foto)")
        } else {
            textoEstadoCamara.text = "No se puede acceder a la cámara"
            textoEstadoCamara.setTextColor(ContextCompat.getColor(this, android.R.color.holo_red_dark))
            Toast.makeText(this, "Permiso de cámara denegado", Toast.LENGTH_SHORT).show()
            Log.i(TAG, "RegistroPerfil: Permiso de cámara denegado")
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro_perfil)
        Log.i(TAG, "RegistroPerfil: onCreate (cargando formulario)")

        // Encontrar las vistas (campos de texto y botones)
        val campoNombres = findViewById<EditText>(R.id.etNombres)
        val campoCorreo = findViewById<EditText>(R.id.etEmail)
        val campoTelefono = findViewById<EditText>(R.id.etTelefono)
        val campoFechaNacimiento = findViewById<EditText>(R.id.etFechaNacimiento)
        val campoDireccion = findViewById<EditText>(R.id.etDireccion)
        
        val botonTomarFoto = findViewById<Button>(R.id.btnTomarFoto)
        textoEstadoCamara = findViewById(R.id.tvCameraStatus)
        val botonGuardar = findViewById<Button>(R.id.btnGuardar)

        // Acción del botón Tomar Foto
        botonTomarFoto.setOnClickListener {
            Log.i(TAG, "RegistroPerfil: Botón 'Tomar Foto' presionado")
            val permiso = ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            if (permiso == PackageManager.PERMISSION_GRANTED) {
                textoEstadoCamara.text = "El usuario concedió el permiso para la cámara"
                textoEstadoCamara.setTextColor(ContextCompat.getColor(this, android.R.color.holo_green_dark))
            } else {
                solicitudPermisoCamara.launch(Manifest.permission.CAMERA)
            }
        }

        // Acción del botón Guardar
        botonGuardar.setOnClickListener {
            Log.i(TAG, "RegistroPerfil: Botón 'Guardar' presionado (se le da guardar)")
            val nombres = campoNombres.text.toString().trim()
            val correo = campoCorreo.text.toString().trim()
            val telefono = campoTelefono.text.toString().trim()
            val fechaNacimiento = campoFechaNacimiento.text.toString().trim()
            val direccion = campoDireccion.text.toString().trim()

            // 1. Validar que no estén vacíos
            if (nombres.isEmpty() || correo.isEmpty() || telefono.isEmpty() || fechaNacimiento.isEmpty() || direccion.isEmpty()) {
                Toast.makeText(this, "Por favor, llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2. Validar correo electrónico
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                campoCorreo.error = "Correo electrónico inválido"
                return@setOnClickListener
            }

            // 3. Validar teléfono
            if (!android.util.Patterns.PHONE.matcher(telefono).matches()) {
                campoTelefono.error = "Número de teléfono inválido"
                return@setOnClickListener
            }

            // 4. Validar fecha
            if (!validarFecha(fechaNacimiento)) {
                campoFechaNacimiento.error = "Formato de fecha inválido (DD/MM/AAAA)"
                return@setOnClickListener
            }

            // Si todo está correcto
            Toast.makeText(this, "Datos guardados correctamente", Toast.LENGTH_SHORT).show()
            Log.i(TAG, "Datos validados y guardados con éxito")
            
            // Enviar datos a la Actividad 3
            val intent = Intent(this, PerfilGuardado::class.java)
            intent.putExtra("nombres", nombres)
            intent.putExtra("correo", correo)
            intent.putExtra("telefono", telefono)
            intent.putExtra("fechaNacimiento", fechaNacimiento)
            intent.putExtra("direccion", direccion)
            startActivity(intent)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.i(TAG, "RegistroPerfil: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.i(TAG, "RegistroPerfil: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.i(TAG, "RegistroPerfil: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.i(TAG, "RegistroPerfil: onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.i(TAG, "RegistroPerfil: onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "RegistroPerfil: onDestroy (se le dio vuelta a la pantalla o se cerró)")
    }

    // Función simple para validar la fecha
    private fun validarFecha(fecha: String): Boolean {
        return try {
            val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            formato.isLenient = false
            formato.parse(fecha)
            true
        } catch (e: Exception) {
            false
        }
    }
}