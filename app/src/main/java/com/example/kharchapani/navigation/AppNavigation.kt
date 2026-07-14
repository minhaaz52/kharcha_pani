package com.example.kharchapani.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.kharchapani.ui.screens.SignUpScreen
import com.example.kharchapani.ui.screens.HomeScreen
import com.example.kharchapani.ui.screens.BillCreationScreen
import com.example.kharchapani.ui.screens.UserSearchScreen
import com.example.kharchapani.ui.screens.SplitDetailScreen
import com.example.kharchapani.ui.screens.UserListScreen
import com.example.kharchapani.ui.viewmodel.AuthViewModel
import com.example.kharchapani.ui.viewmodel.BillViewModel
import com.example.kharchapani.ui.viewmodel.UserViewModel

sealed class Screen(val route: String) {
    object SignUp : Screen("signup")
    object Home : Screen("home")
    object BillCreation : Screen("bill_creation")
    object UserSearch : Screen("user_search/{billTitle}/{billAmount}") {
        fun createRoute(billTitle: String, billAmount: String) =
            "user_search/${billTitle.replace("/", "%2F")}/${billAmount}"
    }
    object SplitDetail : Screen("split_detail") {
        const val BILL_TITLE_ARG = "bill_title"
        const val BILL_AMOUNT_ARG = "bill_amount"
        
        fun createRoute(billTitle: String, billAmount: String) =
            "split_detail?bill_title=${billTitle.replace("&", "%26")}&bill_amount=$billAmount"
    }
    object UserList : Screen("user_list")
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    billViewModel: BillViewModel,
    userViewModel: UserViewModel
) {
    val startDestination = if (authViewModel.isSignedIn()) {
        Screen.Home.route
    } else {
        Screen.SignUp.route
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.SignUp.route) {
            SignUpScreen(
                authViewModel = authViewModel,
                onSignUpSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.SignUp.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Home.route) {
            HomeScreen(
                authViewModel = authViewModel,
                billViewModel = billViewModel,
                onNavigateToBillCreation = {
                    navController.navigate(Screen.BillCreation.route)
                },
                onNavigateToUserList = {
                    navController.navigate(Screen.UserList.route)
                },
                onNavigateToSignUp = {
                    navController.navigate(Screen.SignUp.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.BillCreation.route) {
            BillCreationScreen(
                billViewModel = billViewModel,
                onNavigateToSearch = { billTitle, billAmount ->
                    navController.navigate(Screen.UserSearch.createRoute(billTitle, billAmount))
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.UserSearch.route,
            arguments = listOf(
                navArgument("billTitle") { type = NavType.StringType },
                navArgument("billAmount") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val billTitle = backStackEntry.arguments?.getString("billTitle") ?: ""
            val billAmount = backStackEntry.arguments?.getString("billAmount") ?: ""

            UserSearchScreen(
                billTitle = billTitle.replace("%2F", "/"),
                billAmount = billAmount,
                userViewModel = userViewModel,
                billViewModel = billViewModel,
                onNavigateToSplitDetail = {
                    navController.navigate(
                        Screen.SplitDetail.createRoute(billTitle.replace("%2F", "/"), billAmount)
                    )
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(
            route = Screen.SplitDetail.route,
            arguments = listOf(
                navArgument(Screen.SplitDetail.BILL_TITLE_ARG) {
                    type = NavType.StringType
                    defaultValue = ""
                },
                navArgument(Screen.SplitDetail.BILL_AMOUNT_ARG) {
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ) { backStackEntry ->
            val billTitle = backStackEntry.arguments?.getString(Screen.SplitDetail.BILL_TITLE_ARG) ?: ""
            val billAmount = backStackEntry.arguments?.getString(Screen.SplitDetail.BILL_AMOUNT_ARG) ?: ""

            SplitDetailScreen(
                billTitle = billTitle.replace("%26", "&"),
                billAmount = billAmount,
                billViewModel = billViewModel,
                onBillCreated = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.BillCreation.route) { inclusive = true }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.UserList.route) {
            UserListScreen(
                userViewModel = userViewModel,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}

