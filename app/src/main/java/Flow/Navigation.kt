package Flow

import UI.FirstScreen
import UI.LoginScreen
import UI.SignupScreen
import UI.StudyScreen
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
    navcontroller : NavHostController,
    authViewModel :AuthViewModel
)
{
    val isLoggedIn by authViewModel.isUserLoggedIn.observeAsState()

    val context = navcontroller.context

    val startdestination = if(isLoggedIn==true)
    {
        Screen.FirstScreen.route
    }
    else{
        Screen.LoginScreen.route

    }
    NavHost(navController = navcontroller, startDestination = startdestination) {

        composable(Screen.LoginScreen.route)
        {val context = LocalContext.current
            LoginScreen(authViewModel = authViewModel, context = context, onNavigateToSignUp = {
                navcontroller.navigate(Screen.SignupScreen.route) {
                    popUpTo(Screen.LoginScreen.route) { inclusive = false }
                    launchSingleTop = true
                }            } ,
                onNavigateToHome = {
                    navcontroller.navigate(Screen.FirstScreen.route) {
                        popUpTo(Screen.LoginScreen.route) { inclusive = false }
                        launchSingleTop = true
                    }            })


        }

        composable(Screen.SignupScreen.route)
        {
            SignupScreen(authViewModel = authViewModel , onNavigateToLogin = {
                navcontroller.navigate(Screen.LoginScreen.route)
                {
                    popUpTo(Screen.SignupScreen.route)
                    {
                        inclusive =false
                    }
                    launchSingleTop=true
                }
            })


        }
        composable(Screen.FirstScreen.route)
        {
            FirstScreen(navcontroller ,authViewModel)
        }
        composable(Screen.StudyScreen.route) {
            StudyScreen()
        }

    }

    }