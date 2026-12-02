package com.azam.aiemailgenerator.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.azam.aiemailgenerator.di.AppModule
import com.azam.aiemailgenerator.presentation.auth.ForgotPasswordScreen
import com.azam.aiemailgenerator.presentation.auth.LoginScreen
import com.azam.aiemailgenerator.presentation.auth.SignupScreen
import com.azam.aiemailgenerator.presentation.coverletter.CoverLetterScreen
import com.azam.aiemailgenerator.presentation.dashboard.DashboardScreen
import com.azam.aiemailgenerator.presentation.grammar.GrammarScreen
import com.azam.aiemailgenerator.presentation.home.HomeScreen
import com.azam.aiemailgenerator.presentation.summarizer.SummaryScreen

object Routes {
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val FORGOT_PASSWORD = "forgot_password"
    const val DASHBOARD = "dashboard"
    const val EMAIL_TOOL = "email_tool"
    const val COVER_LETTER_TOOL = "cover_letter_tool"
    const val GRAMMAR_TOOL = "grammar_tool"
    const val SUMMARIZER_TOOL = "summarizer_tool"
}

private const val THIRTY_DAYS_MILLIS = 30L * 24 * 60 * 60 * 1000

@Composable
fun AppNavGraph() {
    val navController: NavHostController = rememberNavController()

    val currentUserId = AppModule.authRepository.getCurrentUserId()
    val lastSignIn = AppModule.authRepository.getLastSignInTimestamp()

    val startDestination = when {
        currentUserId == null -> Routes.LOGIN

        lastSignIn != null &&
                (System.currentTimeMillis() - lastSignIn) > THIRTY_DAYS_MILLIS -> {
            AppModule.authRepository.logout()
            Routes.LOGIN
        }

        else -> Routes.DASHBOARD
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(navController)
        }

        composable(Routes.SIGNUP) {
            SignupScreen(navController)
        }

        composable(Routes.FORGOT_PASSWORD) {
            ForgotPasswordScreen(navController)
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(navController)
        }

        composable(Routes.EMAIL_TOOL) {
            HomeScreen(navController)
        }

        composable(Routes.COVER_LETTER_TOOL) {
            CoverLetterScreen(navController)
        }

        composable(Routes.GRAMMAR_TOOL) {
            GrammarScreen(navController)
        }

        composable(Routes.SUMMARIZER_TOOL) {
            SummaryScreen(navController)
        }
    }
}