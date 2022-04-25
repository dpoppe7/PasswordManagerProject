package com.example.passwordmanagerproject

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.PersistableBundle
import android.view.View
import android.widget.Button

class CreatePINActivity : AppCompatActivity() {

    private val prevStart = "no"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.create_pin_activity)


        //need to modify this so that it appears only when the app is first opened

        val button = findViewById<Button>(R.id.create_pin_button)
        button.setOnClickListener{

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

    }

    override fun onResume() {
        super.onResume()
        val sharedPreferences = getSharedPreferences("myPrefs", Context.MODE_PRIVATE)
        if(sharedPreferences.getBoolean(prevStart, false)) {
            val editor = sharedPreferences.edit()
            editor.putString(prevStart, "yes")
            editor.putBoolean(prevStart, true)
            editor.apply()
        }
        else {
            moveToLogin()
        }
    }

    private fun moveToLogin() {
        val intent =Intent(this, LoginActivity::class.java)
        startActivity(intent)
    }

}