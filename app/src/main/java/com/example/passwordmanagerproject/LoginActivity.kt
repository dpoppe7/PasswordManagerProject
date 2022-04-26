package com.example.passwordmanagerproject

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.preference.PreferenceManager
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity


class LoginActivity : AppCompatActivity() {
    private lateinit var prefs: SharedPreferences
    private lateinit var passwordView: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login_activity)

        /*try {
            val prefs = getSharedPreferences("login", Context.MODE_PRIVATE)
            val password = prefs.getString("password", "")
            if (password!!.isNotEmpty()) {
                startMain()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }*/

        val button = findViewById<Button>(R.id.login_button)    //login button
        button.setOnClickListener{
            passwordView = findViewById(R.id.enterLogin)
            val password = passwordView.text.toString()

            if (password.length != 5) {
                Toast.makeText(applicationContext, R.string.warning_frag, Toast.LENGTH_SHORT).show()
            }
            else {
                val pref = getSharedPreferences("login", Context.MODE_PRIVATE)
                val editor = pref.edit()
                editor.putString("password", password)
                editor.apply()

                startMain()
            }

            /*val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)*/

        }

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