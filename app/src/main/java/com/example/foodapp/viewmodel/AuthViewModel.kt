package com.example.foodapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodapp.model.User
import com.example.foodapp.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(private val repository: UserRepository) : ViewModel() {

    private val _loginSuccess = MutableStateFlow(false)
    val loginSuccess: StateFlow<Boolean> = _loginSuccess

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    fun login(username: String, password: String) {
        viewModelScope.launch {
            val user = repository.loginUser(username, password)
            if (user != null) {
                _currentUser.value = user
                _loginSuccess.value = true
            } else {
                _loginSuccess.value = false
            }
        }
    }

    fun register(username: String, password: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            repository.registerUser(User(username = username, password = password))
            onSuccess()
        }
    }

    fun logout() {
        _loginSuccess.value = false
        _currentUser.value = null
    }

    fun updateProfile(newUsername: String, newPassword: String, newImageUri: String) {
        viewModelScope.launch {
            val currentUser = _currentUser.value
            if (currentUser != null) {
                val updatedUser = currentUser.copy(
                    username = newUsername,
                    password = newPassword,
                    imageUri = newImageUri
                )
                repository.updateUser(updatedUser)
                _currentUser.value = updatedUser
            }
        }
    }
}
