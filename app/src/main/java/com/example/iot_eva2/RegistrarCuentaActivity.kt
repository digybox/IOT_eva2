package com.example.iot_eva2

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import com.google.android.material.textfield.TextInputLayout

class RegistrarCuentaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registrar_cuenta)

        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val tilPassword = findViewById<TextInputLayout>(R.id.tilPassword)
        val btnRegister = findViewById<Button>(R.id.btnRegister)

        btnRegister.setOnClickListener {
            val email = tilEmail.editText?.text.toString()
            val password = tilPassword.editText?.text.toString()

            tilEmail.error = null
            tilPassword.error = null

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
                AlertDialog.Builder(this)
                    .setTitle("Registro Exitoso")
                    .setMessage("Tu cuenta ha sido creada. Ahora puedes iniciar sesión.")
                    .setPositiveButton("Volver") { dialog, which ->
                        finish()
                    }
                    .show()
            }
        }
    }
}