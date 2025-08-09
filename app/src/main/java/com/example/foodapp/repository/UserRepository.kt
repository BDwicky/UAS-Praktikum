package com.example.foodapp.repository

import com.example.foodapp.data.local.UserDao
import com.example.foodapp.model.User

class UserRepository(private val userDao: UserDao) {
    suspend fun registerUser(user: User) {
        userDao.insertUser(user)
    }

    suspend fun loginUser(username: String, password: String): User? {
        return userDao.getUser(username, password)
    }

    suspend fun updateUser(user: User) {
        userDao.updateUser(user)
    }
}
