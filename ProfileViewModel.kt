package com.example.profile

class ProfileViewModel(private val repository: UserRepository) {

    fun getUserName(): String {
        val user = repository.getUser()
        return user?.name ?: "Guest"
    }
}

interface UserRepository {
    fun getUser(): User?
}

data class User(val name: String)
