package com.example.aplicationtest

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttonShowMessage: Button = findViewById(R.id.button_show_message)
        buttonShowMessage.setOnClickListener {
            Toast.makeText(this, "¡Hola, mundo!", Toast.LENGTH_SHORT).show()
        }
    }
}
