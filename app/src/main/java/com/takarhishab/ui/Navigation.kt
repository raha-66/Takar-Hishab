package com.takarhishab.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.takarhishab.viewmodel.ExpenseViewModel

@Composable
fun TakarHishabNavHost(
    navController: NavHostController,
    viewModel: ExpenseViewModel
) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(navController = navController, viewModel = viewModel)
        }
        composable("add") {
            AddExpenseScreen(navController = navController, viewModel = viewModel)
        }
    }
}
