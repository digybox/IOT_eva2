package com.example.iot_eva2

import android.bluetooth.BluetoothAdapter
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilPassword)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvGoRegister = findViewById<TextView>(R.id.tvGoRegister)
        val tvRecover = findViewById<TextView>(R.id.tvRecover)
        val btnCheckBluetooth = findViewById<Button>(R.id.btnCheckBluetooth)

        btnLogin.setOnClickListener {
            val email = tilEmail.editText?.text.toString()
            val password = tilPassword.editText?.text.toString()

            // Limpiar errores previos
            tilEmail.error = null
            tilPassword.error = null

            // Validar campos
            var isValid = true
            if (email.isEmpty()) {
                tilEmail.error = "El correo no puede estar vacío"
                isValid = false
            }
            if (password.isEmpty()) {
                tilPassword.error = "La contraseña no puede estar vacía"
                isValid = false
            }

            if (isValid) {
                // Si todo es correcto, mostrar el diálogo de bienvenida
                AlertDialog.Builder(this)
                    .setTitle("¡Bienvenido!")
                    .setMessage("Has iniciado sesión correctamente.")
                    .setPositiveButton("Aceptar", null)
                    .show()
            }
        }

        tvGoRegister.setOnClickListener {
            startActivity(Intent(this, RegistrarCuentaActivity::class.java))
        }

        tvRecover.setOnClickListener {
            startActivity(Intent(this, RecuperarClaveActivity::class.java))
        }

        btnCheckBluetooth.setOnClickListener {
            checkBluetoothStatus()
        }
    }

    private fun checkBluetoothStatus() {
        val bluetoothAdapter = BluetoothAdapter.getDefaultAdapter()
        val message = if (bluetoothAdapter == null) {
            "Este dispositivo no soporta Bluetooth"
        } else {
            if (bluetoothAdapter.isEnabled) {
                "El Bluetooth está activado"
            } else {
                "El Bluetooth está desactivado"
            }
        }

        AlertDialog.Builder(this)
            .setTitle("Estado del Bluetooth")
            .setMessage(message)
            .setPositiveButton("Entendido", null)
            .show()
    }
}