package Flow

import UI.FirstScreen
import UI.LoginScreen
import UI.SignupScreen
import UI.StudyScreen
import UI.OptionScreen
import UI.DyslexiaScreen   // ✅ import the new Composable screen
import UI.QuizScreen
import UI.SecondScreen
import ViewModels.AuthViewModel
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

@Composable
fun Navigation(
    navcontroller: NavHostController,
    authViewModel: AuthViewModel
) {
    val isLoggedIn by authViewModel.isUserLoggedIn.observeAsState()
    val startDestination = if (isLoggedIn == true) {
        Screen.ScreenOptions.route
    } else {
        Screen.LoginScreen.route
    }

    NavHost(navController = navcontroller, startDestination = startDestination) {

        composable(Screen.LoginScreen.route) {
            val context = LocalContext.current
            LoginScreen(
                authViewModel = authViewModel,
                context = context,
                onNavigateToSignUp = {
                    navcontroller.navigate(Screen.SignupScreen.route) {
                        popUpTo(Screen.LoginScreen.route) { inclusive = false }
                        launchSingleTop = true
                    }
                },
                onNavigateToHome = {
                    navcontroller.navigate(Screen.ScreenOptions.route) {
                        popUpTo(Screen.LoginScreen.route) { inclusive = false }
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(Screen.SignupScreen.route) {
            SignupScreen(authViewModel = authViewModel, onNavigateToLogin = {
                navcontroller.navigate(Screen.LoginScreen.route) {
                    popUpTo(Screen.SignupScreen.route) { inclusive = false }
                    launchSingleTop = true
                }
            })
        }

        composable(Screen.ScreenOptions.route) {
            OptionScreen(

                navController = navcontroller,
                authViewModel = authViewModel
            )
        }

        composable(Screen.FirstScreen.route) {
            FirstScreen(navcontroller, authViewModel)
        }

        composable(Screen.StudyScreen.route) {
            StudyScreen()
        }

        // Add DyslexiaScreen here
        composable(Screen.DyslexiaScreen.route) {
            DyslexiaScreen()
        }
        composable(Screen.QuizScreen.route) {
            QuizScreen()
        }
        composable(Screen.SecondScreen.route)
        {
            SecondScreen(navcontroller, authViewModel) }

    }
}
