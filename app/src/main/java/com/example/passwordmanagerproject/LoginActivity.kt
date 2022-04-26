package com.example.passwordmanagerproject

import com.google.android.material.snackbar.Snackbar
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

//    private fun validatePIN() {
//
//          if pinInput != stored pin then display snackbar
//          else PIN is valid and app should open
//
//        val snackbar = Snackbar.make (
//            findViewById(R.id.coordinator_layout), R.string.invalid_pin, Snackbar.LENGTH_LONG)
//        snackbar.setAction(R.string.ok) {
//
//        }
//    }

}