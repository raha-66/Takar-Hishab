package com.takarhishab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.takarhishab.data.ExpenseDatabase
import com.takarhishab.repository.ExpenseRepository
import com.takarhishab.ui.TakarHishabNavHost
import com.takarhishab.viewmodel.ExpenseViewModel
import com.takarhishab.viewmodel.ExpenseViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TakarHishabApp()
        }
    }
}

@Composable
fun TakarHishabApp() {
    val database = remember { ExpenseDatabase.getDatabase(context = androidx.compose.ui.platform.LocalContext.current) }
    val repository = remember { ExpenseRepository(database.expenseDao()) }
    val factory = remember { ExpenseViewModelFactory(repository) }
    val viewModel: ExpenseViewModel = viewModel(factory = factory)
    val navController = rememberNavController()

    MaterialTheme {
        TakarHishabNavHost(navController = navController, viewModel = viewModel)
    }
}
