package com.tecsup.lab05

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Esto carga el diseño básico (el que dice Hello World)
        setContentView(R.layout.activity_main)

        // PASO 8: Crear la orden para saltar a la otra pantalla
        val intent = Intent(this, CursoActivity::class.java)

        // Iniciar el salto
        startActivity(intent)

        // OPCIONAL: Cerrar esta pantalla para que no quede de fondo
        finish()
    }
}