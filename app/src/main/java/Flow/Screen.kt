package Flow

sealed class Screen(val route : String) {
    object LoginScreen : Screen("Login")
    object SignupScreen : Screen("Signup")
    object FirstScreen : Screen("FirstScreen")
    object StudyScreen : Screen("StudyScreen")
    object ScreenOptions : Screen("option")
    object DyslexiaScreen : Screen("dyslexia_screen")
    object QuizScreen : Screen("quiz_screen")



}