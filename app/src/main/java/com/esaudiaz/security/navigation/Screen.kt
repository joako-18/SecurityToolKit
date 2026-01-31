package com.esaudiaz.security.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object LeakChecker : Screen("leak_checker")
    object PasswordGenerator : Screen("password_generator")
    object SubdomainScanner : Screen("subdomain_scanner")
}
