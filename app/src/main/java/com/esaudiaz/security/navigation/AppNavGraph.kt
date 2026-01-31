package com.esaudiaz.security.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.esaudiaz.security.core.di.AppContainer
import com.esaudiaz.security.features.leakchecker.di.LeakCheckerModule
import com.esaudiaz.security.features.leakchecker.presentation.screens.LeakCheckerScreen
import com.esaudiaz.security.features.passwordgenerator.di.PasswordGeneratorModule
import com.esaudiaz.security.features.passwordgenerator.presentation.screens.PasswordGeneratorScreen
import com.esaudiaz.security.features.subdomainscanner.di.SubdomainScannerModule
import com.esaudiaz.security.features.subdomainscanner.presentation.screens.SubdomainScannerScreen
import com.esaudiaz.security.presentation.screens.HomeScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    appContainer: AppContainer
) {
    val leakCheckerModule = LeakCheckerModule(appContainer)
    val passwordGeneratorModule = PasswordGeneratorModule(appContainer)
    val subdomainScannerModule = SubdomainScannerModule(appContainer)

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToLeakChecker = { navController.navigate(Screen.LeakChecker.route) },
                onNavigateToPasswordGenerator = { navController.navigate(Screen.PasswordGenerator.route) },
                onNavigateToSubdomainScanner = { navController.navigate(Screen.SubdomainScanner.route) }
            )
        }

        composable(Screen.LeakChecker.route) {
            LeakCheckerScreen(
                factory = leakCheckerModule.provideLeakCheckerViewModelFactory()
            )
        }

        composable(Screen.PasswordGenerator.route) {
            PasswordGeneratorScreen(
                factory = passwordGeneratorModule.providePasswordGeneratorViewModelFactory()
            )
        }

        composable(Screen.SubdomainScanner.route) {
            SubdomainScannerScreen(
                factory = subdomainScannerModule.provideSubdomainScannerViewModelFactory()
            )
        }
    }
}
