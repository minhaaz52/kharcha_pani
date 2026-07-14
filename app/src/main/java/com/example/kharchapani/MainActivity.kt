package com.example.kharchapani

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.example.kharchapani.data.repository.BillRepository
import com.example.kharchapani.data.repository.UserRepository
import com.example.kharchapani.data.storage.SharedPrefStorage
import com.example.kharchapani.navigation.AppNavigation
import com.example.kharchapani.ui.theme.KharchaPaniTheme
import com.example.kharchapani.ui.viewmodel.AuthViewModel
import com.example.kharchapani.ui.viewmodel.BillViewModel
import com.example.kharchapani.ui.viewmodel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        
        // Initialize repositories
        val storage = SharedPrefStorage(this)
        val userRepository = UserRepository(storage)
        val billRepository = BillRepository(storage, userRepository)
        
        // Initialize ViewModels
        val authViewModel = AuthViewModel(userRepository)
        val billViewModel = BillViewModel(billRepository, userRepository)
        val userViewModel = UserViewModel(userRepository)
        
        setContent {
            KharchaPaniTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    KharchaPaniApp(
                        authViewModel = authViewModel,
                        billViewModel = billViewModel,
                        userViewModel = userViewModel
                    )
                }
            }
        }
    }
}

@Composable
fun KharchaPaniApp(
    authViewModel: AuthViewModel,
    billViewModel: BillViewModel,
    userViewModel: UserViewModel
) {
    val navController = rememberNavController()
    
    AppNavigation(
        navController = navController,
        authViewModel = authViewModel,
        billViewModel = billViewModel,
        userViewModel = userViewModel
    )
}