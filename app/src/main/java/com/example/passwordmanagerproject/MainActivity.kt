package com.example.passwordmanagerproject

import android.content.Intent
import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import com.example.passwordmanagerproject.model.Account
import com.example.passwordmanagerproject.model.AccountInfo
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModelProvider
import com.example.passwordmanagerproject.viewmodel.AccountViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var optionsMenu: Menu
    private lateinit var entryRecyclerView: RecyclerView
    private var entryAdapter = Adapter(mutableListOf())
    private val accountsViewModel: AccountViewModel by lazy {
        ViewModelProvider(this).get(AccountViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        entryRecyclerView = findViewById(R.id.entry_recycler_view)
        entryRecyclerView.layoutManager = LinearLayoutManager(applicationContext)


        // Show the entries
        accountsViewModel.accountListLiveData.observe(
            this, {accountList ->
                updateActivity(accountList)
            }
        )

       //updateActivity(accountsViewModel.getAccounts())
    }
    private fun updateActivity(entriesList: List<Account>) {
        entryAdapter = Adapter(entriesList as MutableList<Account>)
        entryRecyclerView.adapter = entryAdapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_appbar_menu, menu)
        optionsMenu = menu!!
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.settings -> {
                val intent = Intent(this, SettingsActivity::class.java)
                startActivity(intent)
                true
            }
            R.id.add -> {
                val intent = Intent(this, AddEntry::class.java)
                startActivity(intent)
                true
            }
            R.id.about -> {
                val intent = Intent(this, AboutAppActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private inner class EntryHolder(inflater: LayoutInflater, parent: ViewGroup?) :
        RecyclerView.ViewHolder(inflater.inflate(R.layout.recycler_view_items, parent, false)),
        View.OnClickListener {

        private var account: Account? = null
        private val accountTextView: TextView

        init {
            itemView.setOnClickListener(this)
            accountTextView = itemView.findViewById(R.id.entry_text_view)
        }

        fun bind(account: Account, position: Int) {
            this.account = account
            accountTextView.text = account.acctName

            // Background color
            accountTextView.setBackgroundColor(Color.DKGRAY)
        }

        override fun onClick(view: View) {
            val intent = Intent(this@MainActivity, SelectedEntry::class.java)
            intent.putExtra(SelectedEntry.EXTRA_ACCOUNT_ID, account!!.id)
            intent.putExtra(SelectedEntry.EXTRA_ACCOUNT_NAME, account!!.acctName)

            startActivity(intent)
        }

    }


    private inner class Adapter(private val entriesList: MutableList<Account>) :
        RecyclerView.Adapter<EntryHolder>(){

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntryHolder {
            val layoutInflater = LayoutInflater.from(applicationContext)
            return EntryHolder(layoutInflater, parent)
        }

        override fun onBindViewHolder(holder: EntryHolder, position: Int) {
            holder.bind(entriesList[position], position)
        }

        override fun getItemCount(): Int {
            return entriesList.size
        }
    }
}