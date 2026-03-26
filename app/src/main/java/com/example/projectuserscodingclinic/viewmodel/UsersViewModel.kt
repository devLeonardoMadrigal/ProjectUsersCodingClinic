package com.example.projectuserscodingclinic.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.projectuserscodingclinic.model.UserResponse
import com.example.projectuserscodingclinic.model.UserResponseItem
import com.example.projectuserscodingclinic.repository.UsersRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


sealed class UiScreenState{
    data class Loading(val users: List<UserResponseItem> = emptyList()): UiScreenState()
    data class Success(val users: List<UserResponseItem>): UiScreenState()
    data class Error(val errorMessage: String): UiScreenState()
}

@HiltViewModel
class UsersViewModel @Inject constructor(
    private val usersRepository : UsersRepository
) : ViewModel()  {

    private val _usersData = MutableStateFlow<UiScreenState>(UiScreenState.Loading())
    val usersData: StateFlow<UiScreenState> = _usersData.asStateFlow()

    fun fetchUsers(){
        viewModelScope.launch {
            try {
                val userList = usersRepository.getUsers()
                _usersData.value = UiScreenState.Success(userList)
            } catch (e: Exception){
                _usersData.value = UiScreenState.Error(e.message ?: "Unknown error")
            }
        }
    }

    init {
        fetchUsers()
    }

}