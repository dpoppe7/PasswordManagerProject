package com.example.passwordmanagerproject.viewmodel

import android.app.Application
import androidx.lifecycle.LiveData
import com.example.passwordmanagerproject.model.Account
import com.example.passwordmanagerproject.repo.AccountRepository

class AccountViewModel(application: Application) {

    private val accountRepo = AccountRepository.getInstance(application.applicationContext)

    fun getAccounts(): LiveData<List<Account>> = accountRepo.getAccounts()

    fun addAccount(account: Account) = accountRepo.addAccount(account)

    fun deleteAccount(account: Account) = accountRepo.deleteAccount(account)
}