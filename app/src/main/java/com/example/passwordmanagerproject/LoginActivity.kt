package com.example.passwordmanagerproject

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login_activity)

        val button = findViewById<Button>(R.id.login_button)
        button.setOnClickListener{

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        val createButton = findViewById<Button>(R.id.create_activity_button)
        createButton.setOnClickListener {
            val intent = Intent(this, CreatePINActivity::class.java)
            startActivity(intent)
        }
    }

    private fun validatePIN() {

    }

}