package com.example.passwordmanagerproject.repo

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.passwordmanagerproject.model.Account
import com.example.passwordmanagerproject.model.AccountInfo

@Database(entities =[Account::class, AccountInfo::class], version = 2)
abstract class AccountDatabase: RoomDatabase() {
    abstract fun accountDao(): AccountDao
    abstract fun accountInfoDao(): AccountInfoDao
}