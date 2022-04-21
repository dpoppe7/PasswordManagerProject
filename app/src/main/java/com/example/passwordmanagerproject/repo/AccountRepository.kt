package com.example.passwordmanagerproject.repo

import android.content.Context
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



}