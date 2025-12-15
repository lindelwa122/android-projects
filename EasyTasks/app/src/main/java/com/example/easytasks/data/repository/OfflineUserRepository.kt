package com.example.easytasks.data.repository

import com.example.easytasks.data.dao.UserDao
import com.example.easytasks.data.models.User
import kotlinx.coroutines.flow.Flow

class OfflineUserRepository(private val userDao: UserDao) : UserRepository {
    override suspend fun insertUser(user: User) = userDao.insert(user)

    override suspend fun updateUser(user: User) = userDao.update(user)

    override fun getUserStream(): Flow<User> = userDao.getUser()
}