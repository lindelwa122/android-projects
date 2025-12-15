package com.example.easytasks.data.repository

import com.example.easytasks.data.models.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    /**
     * Insert user in the data source
     */
    suspend fun insertUser(user: User)

    /**
     * Update user in the data source
     */
    suspend fun updateUser(user: User)

    /**
     * Retrieve user from the given data source
     */
    fun getUserStream(): Flow<User>
}