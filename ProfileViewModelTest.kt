package com.example.profile

import org.junit.Assert.assertEquals
import org.junit.Test

class ProfileViewModelTest {

    @Test
    fun returnsGuestWhenUserIsNull() {
        val fakeRepo = object : UserRepository {
            override fun getUser(): User? = null
        }
        val viewModel = ProfileViewModel(fakeRepo)
        assertEquals("Guest", viewModel.getUserName())
    }

    @Test
    fun returnsUserNameWhenNotNull() {
        val fakeRepo = object : UserRepository {
            override fun getUser(): User? = User("Ashfar")
        }
        val viewModel = ProfileViewModel(fakeRepo)
        assertEquals("Ashfar", viewModel.getUserName())
    }
}
