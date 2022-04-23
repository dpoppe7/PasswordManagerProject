package com.example.passwordmanagerproject.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.passwordmanagerproject.model.Account
import com.example.passwordmanagerproject.repo.AccountRepository

class AccountViewModel(application: Application): AndroidViewModel(application) {

    private val accountRepo = AccountRepository.getInstance(application.applicationContext)

    val accountListLiveData: LiveData<List<Account>> = accountRepo.getAccounts()

    fun addAccount(account: Account) = accountRepo.addAccount(account)

    fun deleteAccount(account: Account) = accountRepo.deleteAccount(account)
}