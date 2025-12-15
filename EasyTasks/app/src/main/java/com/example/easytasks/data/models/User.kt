package com.example.easytasks.data.models

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val username: String,
    @ColumnInfo(name = "session_expiry_date")
    val sessionExpiryDateInMill: Int,
    val password: String,
)