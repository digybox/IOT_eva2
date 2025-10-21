package com.example.iot_eva2

import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import com.google.android.material.textfield.TextInputLayout

class RecuperarClaveActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_recuperar_clave)

        val tilEmail = findViewById<TextInputLayout>(R.id.tilEmail)
        val btnSend = findViewById<Button>(R.id.btnSend)

        btnSend.setOnClickListener {
            val email = tilEmail.editText?.text.toString()

            tilEmail.error = null

            if (email.isEmpty()) {
                tilEmail.error = "El correo no puede estar vacío"
            } else {
                AlertDialog.Builder(this)
                    .setTitle("Correo Enviado")
                    .setMessage("Se han enviado las instrucciones para recuperar tu contraseña a tu correo electrónico.")
                    .setPositiveButton("Aceptar") { dialog, which ->
                        finish()
                    }
                    .show()
            }
        }
    }
}