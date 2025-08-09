package com.example.foodapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import com.example.foodapp.R
import com.example.foodapp.ui.screen.food.FoodNavGraph
import com.example.foodapp.viewmodel.FoodViewModel
import com.example.foodapp.viewmodel.AuthViewModel
import com.example.foodapp.navigation.Screen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel,
    foodViewModel: FoodViewModel
) {
    val navController = rememberNavController()
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Food App") },
                actions = {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .wrapContentSize(Alignment.TopEnd)
                    ) {
                        IconButton(onClick = { expanded = true }) {
                            Icon(
                                painter = painterResource(id = R.drawable.icon_user),
                                contentDescription = "User Icon"
                            )
                        }

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Ubah Profile") },
                                onClick = {
                                    expanded = false
                                    navController.navigate(Screen.EditProfile.route)
                                }
                            )
                            DropdownMenuItem(
                                text = { Text("Logout") },
                                onClick = {
                                    expanded = false
                                    authViewModel.logout()
                                    navController.navigate(Screen.Login.route) {
                                        popUpTo(Screen.EditProfile.route) { inclusive = true }
                                        popUpTo(Screen.Home.route) { inclusive = true }
                                        launchSingleTop = true
                                    }
                                }
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        FoodNavGraph(
            navController = navController,
            foodViewModel = foodViewModel,
            authViewModel = authViewModel,
            modifier = modifier.padding(padding)
        )
    }
}
