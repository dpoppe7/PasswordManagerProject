package com.example.passwordmanagerproject

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.preference.PreferenceFragmentCompat
import androidx.recyclerview.widget.LinearLayoutManager

class SelectedEntry :  AppCompatActivity() {
    private lateinit var optionsMenu: Menu

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.selected_entry)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.selected_entry_appbar, menu)
        optionsMenu = menu!!
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.edit -> {
                /*val intent = Intent(this, EditEntry::class.java)
                startActivity(intent)*/
                true
            }
            R.id.delete -> {
               // To do: Instead of opening a new activity, Update current activity.
               //        Delete selected entry data and display "Entry Deleted. Undo"
               // replace this:
               /*val intent = Intent(this, DeleteEntry::class.java)
                startActivity(intent)*/

                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}