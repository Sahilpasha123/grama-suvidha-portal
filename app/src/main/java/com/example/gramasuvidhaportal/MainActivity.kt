package com.example.gramasuvidhaportal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gramasuvidhaportal.navigation.Screen
import com.example.gramasuvidhaportal.ui.screens.*
import com.example.gramasuvidhaportal.ui.theme.AppLanguage
import com.example.gramasuvidhaportal.ui.theme.GramaSuvidhaPortalTheme
import com.example.gramasuvidhaportal.ui.theme.ProvideTranslatableStrings

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var currentLanguage by remember { mutableStateOf(AppLanguage.ENGLISH) }

            GramaSuvidhaPortalTheme {
                ProvideTranslatableStrings(language = currentLanguage) {
                    AppNavigation(
                        onLanguageChange = { language ->
                            currentLanguage = language
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun AppNavigation(onLanguageChange: (AppLanguage) -> Unit) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(onTimeout = {
                navController.navigate(Screen.LanguageSelection.route) {
                    popUpTo(Screen.Splash.route) { inclusive = true }
                }
            })
        }
        composable(Screen.LanguageSelection.route) {
            LanguageSelectionScreen(
                onLanguageSelected = { language ->
                    onLanguageChange(language)
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(Screen.LanguageSelection.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onLoginClick = { navController.navigate(Screen.Login.route) },
                onRegisterClick = { navController.navigate(Screen.Register.route) }
            )
        }
        composable(Screen.Login.route) {
            LoginScreen(onLoginSuccess = {
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Welcome.route) { inclusive = true }
                }
            })
        }
        composable(Screen.Register.route) {
            RegisterScreen(
                onRegisterSuccess = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Welcome.route) { inclusive = true }
                    }
                },
                onLoginClick = {
                    navController.navigate(Screen.Login.route) {
                        launchSingleTop = true
                    }
                }
            )
        }
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToProjects = { tabIndex, category -> 
                    navController.navigate(Screen.ProjectList.createRoute(tabIndex, category)) 
                },
                onNavigateToFeedback = { navController.navigate(Screen.Feedback.createRoute("1")) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }
        composable(
            route = Screen.ProjectList.route,
            arguments = listOf(
                navArgument("tab") { 
                    type = NavType.IntType
                    defaultValue = 0 
                },
                navArgument("category") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) { backStackEntry ->
            val initialTab = backStackEntry.arguments?.getInt("tab") ?: 0
            val category = backStackEntry.arguments?.getString("category")
            ProjectListScreen(
                initialTab = initialTab,
                filterCategory = category,
                onBack = { navController.popBackStack() },
                onProjectClick = { projectId ->
                    navController.navigate(Screen.ProjectDetail.createRoute(projectId))
                }
            )
        }
        composable(Screen.ProjectDetail.route) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getString("projectId") ?: "1"
            ProjectDetailScreen(
                projectId = projectId,
                onBack = { navController.popBackStack() },
                onReportIssue = { navController.navigate(Screen.ReportIssue.route) },
                onGiveRating = { navController.navigate(Screen.Feedback.createRoute(projectId)) }
            )
        }
        composable(Screen.Feedback.route) { backStackEntry ->
            val projectId = backStackEntry.arguments?.getString("projectId") ?: "1"
            FeedbackScreen(
                projectId = projectId,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Screen.ReportIssue.route) {
            IssueReportingScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Notifications.route) {
            NotificationsScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Offline.route) {
            OfflineScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Profile.route) {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onNavigateToAdmin = { navController.navigate(Screen.AdminDashboard.route) },
                onLogout = {
                    navController.navigate(Screen.Welcome.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.AdminDashboard.route) {
            AdminDashboardScreen(
                onBack = { navController.popBackStack() },
                onNavigateToProjects = { tabIndex ->
                    navController.navigate(Screen.ProjectList.createRoute(tabIndex))
                }
            )
        }
    }
}
