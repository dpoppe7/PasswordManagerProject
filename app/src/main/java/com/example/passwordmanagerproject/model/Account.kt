package com.example.passwordmanagerproject.model

import androidx.annotation.NonNull
import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Account(

    @PrimaryKey(autoGenerate = true)
    var id: Long = 0,

    @NonNull
    var acctName: String = ""
)