package com.example.passwordmanagerproject.repo

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.room.Room
import com.example.passwordmanagerproject.model.Account
import com.example.passwordmanagerproject.model.AccountInfo


class AccountRepository private constructor(context: Context) {

    companion object {
        private var instance: AccountRepository? = null

        fun getInstance(context: Context): AccountRepository {
            if (instance == null) {
                instance = AccountRepository(context)
        }
        return instance!!
        }
    }

    private val database: AccountDatabase = Room.databaseBuilder(
        context.applicationContext,
        AccountDatabase::class.java,
        "account.db"
    )
        .allowMainThreadQueries()
        .build()

    private val accountDao = database.accountDao()
    private val accountInfoDao = database.accountInfoDao()

    init {
        if (accountDao.getAccounts().value?.isEmpty() == null) {
            addTestData()
        }
    }

    fun getAccounts(): LiveData<List<Account>> = accountDao.getAccounts()

    fun addAccount(account: Account) {
        account.id = accountDao.addAccount(account)
    }

    fun deleteAccount(account: Account) = accountDao.deleteAccount(account)

    fun getAccountInfo(accountID: Long): LiveData<AccountInfo?> = accountInfoDao.getAccountInfo(accountID)

    fun updateAccountInfo(accountInfo: AccountInfo) = accountInfoDao.updateAccountInfo(accountInfo)

    fun deleteAccountInfo(accountInfo: AccountInfo) = accountInfoDao.deleteAccountInfo(accountInfo)

    private fun addTestData() {
        //left as var for testing purposes
        var accountID = accountDao.addAccount(Account(acctName = "Test"))
        accountInfoDao.addAccountInfo(
            AccountInfo(
                acctUserID = "Hello",
                acctUserPassword = "password123",
                isPwned = false,
                acctIDNum = accountID
            )
        )
    }

}