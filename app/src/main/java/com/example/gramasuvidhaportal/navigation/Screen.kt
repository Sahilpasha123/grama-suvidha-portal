package com.example.gramasuvidhaportal.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object LanguageSelection : Screen("language_selection")
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object ProjectList : Screen("project_list?tab={tab}&category={category}") {
        fun createRoute(tab: Int = 0, category: String? = null) = 
            "project_list?tab=$tab" + (if (category != null) "&category=$category" else "")
    }
    object ProjectDetail : Screen("project_detail/{projectId}") {
        fun createRoute(projectId: String) = "project_detail/$projectId"
    }
    object Feedback : Screen("feedback/{projectId}") {
        fun createRoute(projectId: String) = "feedback/$projectId"
    }
    object ReportIssue : Screen("report_issue")
    object Notifications : Screen("notifications")
    object Offline : Screen("offline")
    object Profile : Screen("profile")
    object AdminDashboard : Screen("admin_dashboard")
}
