package com.example.projectuserscodingclinic.repository

import com.example.projectuserscodingclinic.data.UsersApi
import com.example.projectuserscodingclinic.model.UserResponseItem
import javax.inject.Inject

class UsersRepository @Inject constructor(private val usersApi: UsersApi) {
    suspend fun getUsers(): List<UserResponseItem>{
        return usersApi.getUsers()
    }
}