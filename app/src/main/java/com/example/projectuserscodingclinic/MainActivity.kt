package com.example.projectuserscodingclinic

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Label
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.projectuserscodingclinic.ui.theme.ProjectUsersCodingClinicTheme
import com.example.projectuserscodingclinic.viewmodel.UiScreenState
import com.example.projectuserscodingclinic.viewmodel.UsersViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProjectUsersCodingClinicTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    UsersScreen()
                }
            }
        }
    }
}


@Composable
fun UsersScreen(viewModel: UsersViewModel = hiltViewModel()) {
    val uiState by viewModel.usersData.collectAsState()
    val state = uiState

    var searchText by remember { mutableStateOf("") }


    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {

        when(state){
            is UiScreenState.Error -> Text("ERROR ${state.errorMessage}")
            is UiScreenState.Loading -> CircularProgressIndicator()
            is UiScreenState.Success -> Column() {
                Row(modifier = Modifier.fillMaxWidth()) {
                    TextField(
                        label = { Text("Search user") },
                        value = searchText,
                        onValueChange = {newText: String -> searchText = newText}
                    )
                }

                Row(modifier = Modifier.fillMaxWidth()) {
                    LazyColumn(modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        val filteredUsers = state.users.filter { it.name.contains(searchText) }
                        items(filteredUsers){ currentUser ->
                            Text(currentUser.name)
                        }
                    }
                }
            }
        }
    }
}