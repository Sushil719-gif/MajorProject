package Flow

sealed class Screen(val route : String) {
    object LoginScreen : Screen("Login")
    object SignupScreen : Screen("Signup")
    object FirstScreen : Screen("FirstScreen")
    object StudyScreen : Screen("StudyScreen")



}