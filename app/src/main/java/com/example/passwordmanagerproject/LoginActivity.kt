package com.example.passwordmanagerproject

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class LoginActivity : AppCompatActivity() {
    private lateinit var prefs: SharedPreferences
    private lateinit var pinView: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login_activity)

        //login button
        val button = findViewById<Button>(R.id.login_button)
        button.setOnClickListener{
            pinView = findViewById(R.id.enterLogin)
            val pin = pinView.text.toString()

            if (pin.length != 5) {
                Toast.makeText(applicationContext, R.string.warning_frag, Toast.LENGTH_SHORT).show()
            }
            else {
                //get key from Shared Preferences file
                //check if key is found in in Shared Preferences
                prefs = getSharedPreferences("login", Context.MODE_PRIVATE)

                val value = prefs.getString("pin", null)

                //If value is null the key doesn't exist in Shared Preferences
                if (value != null) {
                    if (value == pin) {
                        startMain()
                    }
                    else{
                        Toast.makeText(applicationContext, R.string.invalid_login, Toast.LENGTH_SHORT).show()
                    }
                }
            }

        }

        //create pin button
        val createButton = findViewById<Button>(R.id.create_activity_button)
        createButton.setOnClickListener {
            val intent = Intent(this, CreatePINActivity::class.java)
            startActivity(intent)
        }
    }

    private fun startMain(){
        val mainIntent = Intent(this, MainActivity::class.java)
        startActivity(mainIntent)
        finish()
    }

}