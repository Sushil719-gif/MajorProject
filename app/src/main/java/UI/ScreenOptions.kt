package UI

import Flow.Screen
import ViewModels.AuthViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import DataClass.Result

@Composable
fun OptionScreen(
    navController: NavController,
    authViewModel: AuthViewModel
) {
    val currentUser by authViewModel.currentUser.observeAsState()
    val userGreeting = when (val result = currentUser) {
        is Result.Success -> {
            val email = result.data.email ?: "User"
            val username = email.substringBefore("@")
            "Hi, $username"
        }
        else -> "Hi, User"
    }


    // Fetch user info when screen opens
    LaunchedEffect(Unit) {
        authViewModel.getCurrentUser()
    }

    // Full-screen Box with dark, unique gradient
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0D1B2A), // Dark Blue/Navy
                        Color(0xFF1B263B), // Deep Blue
                        Color(0xFF415A77), // Muted Blue
                        Color(0xFF778DA9)  // Soft Blue/Grey
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
        ) {
            // Greeting + Logout
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = userGreeting,
                    color = Color.White,
                    style = MaterialTheme.typography.bodyLarge
                )

                TextButton(
                    onClick = {
                        authViewModel.logout()
                        navController.navigate(Screen.LoginScreen.route) {
                            popUpTo(Screen.ScreenOptions.route) { inclusive = true }
                        }
                    }
                ) {
                    Text("Logout", color = Color.Red)
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Dyslexia Button
            Button(
                onClick = { navController.navigate(Screen.DyslexiaScreen.route) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF1F4287),
                    contentColor = Color.White
                )
            ) {
                Text("Having Dyslexia?")
            }

            // Normal Button
            Button(
                onClick = { navController.navigate(Screen.FirstScreen.route) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4A4E69),
                    contentColor = Color.White
                )
            ) {
                Text("Normal")
            }

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}
