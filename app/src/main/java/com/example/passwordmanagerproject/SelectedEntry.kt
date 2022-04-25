package com.example.passwordmanagerproject

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.preference.PreferenceFragmentCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.passwordmanagerproject.model.Account
import com.example.passwordmanagerproject.model.AccountInfo
import com.example.passwordmanagerproject.model.UserData
import com.example.passwordmanagerproject.viewmodel.UserDataViewModel
import java.net.PasswordAuthentication

class SelectedEntry : AppCompatActivity() {
    private lateinit var optionsMenu: Menu
    private lateinit var accountTextView: TextView
    private lateinit var usernameTextView: TextView
    private lateinit var passwordTextView: TextView




    private lateinit var account: Account
    private lateinit var accountInfo: AccountInfo
    private lateinit var userData: UserData
   private val userDataViewModel: UserDataViewModel by lazy {
        ViewModelProvider(this).get(UserDataViewModel::class.java)
    }

    companion object {
        const val EXTRA_ACCOUNT_ID = "com.example.passwordmanagerproject.account_id"
        const val EXTRA_ACCOUNT_NAME = "com.example.passwordmanagerproject.account_name"
        const val EXTRA_ACCOUNT_INFO_ID = "com.example.passwordmanagerproject.accountinfo_id"
        const val EXTRA_ACCOUNT_INFO_USERID = "com.example.passwordmanagerproject.accountinfo_acctUserID"
        const val EXTRA_ACCOUNT_INFO_USERPASSWORD = "com.example.passwordmanagerproject.accountinfo_acctUserPassword"
        const val EXTRA_ACCOUNT_INFO_ISPWNED = "com.example.passwordmanagerproject.accountinfo_isPwned"
        const val EXTRA_ACCOUNT_INFO_IDNUM = "com.example.passwordmanagerproject.accountinfo_acctidnum"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.selected_entry)

        accountTextView = findViewById(R.id.account_input_textview)
        usernameTextView = findViewById(R.id.username_input_textview)
        passwordTextView = findViewById(R.id.password_input_textview)


        //Provides the account name
        val accountUID = intent.getLongExtra(EXTRA_ACCOUNT_ID, 0)



        val tempUserData = userDataViewModel.getUserData(accountUID)
        if (tempUserData != null) {
            userData = tempUserData
            setTitle(userData.acctName)
            accountTextView.text = userData.acctName
            usernameTextView.text = userData.acctID
            passwordTextView.text = userData.acctPassword
        }
       /* accountInfo = AccountInfo(  accountInfo_ID,
                                    accountInfo_acctUserID!!,
                                    accountInfo_acctUserPassword!!,
                                    accountInfo_IsPwned,
                                    accountInfo_acctIDNum  )*/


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