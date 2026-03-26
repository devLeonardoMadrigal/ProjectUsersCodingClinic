package com.example.projectuserscodingclinic.data

import com.example.projectuserscodingclinic.model.UserResponseItem
import retrofit2.http.GET

interface UsersApi {
    @GET("users")
    suspend fun getUsers(): List<UserResponseItem>
}