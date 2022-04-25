package com.example.passwordmanagerproject.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.passwordmanagerproject.model.UserData
import com.example.passwordmanagerproject.repo.UserDataRepository

class UserDataViewModel(application: Application): AndroidViewModel(application) {

        private val userDataRepo = UserDataRepository.getInstance(application.applicationContext)

        val userDataListLiveData: LiveData<List<UserData>> = userDataRepo.getUserDataList()

        fun getUserDataLiveData(userID: Long): LiveData<UserData?> = userDataRepo.getUserData(userID)

        fun addUserData(userData: UserData) = userDataRepo.addUserData(userData)

        fun deleteUserData(userData: UserData) = userDataRepo.deleteUserData(userData)

        fun blowItUp() = userDataRepo.blowItUp()
    }
