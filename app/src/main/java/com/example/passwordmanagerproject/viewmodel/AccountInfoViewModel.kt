package com.example.passwordmanagerproject.viewmodel

import android.app.Application
import com.example.passwordmanagerproject.model.AccountInfo
import com.example.passwordmanagerproject.repo.AccountRepository

class AccountInfoViewModel(application: Application) {

    private val accountRepo = AccountRepository.getInstance(application.applicationContext)

    fun getAccountInfo(accountId: Long) = accountRepo.getAccountInfo(accountId)
}