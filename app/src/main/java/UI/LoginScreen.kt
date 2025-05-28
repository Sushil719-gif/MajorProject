package UI

import com.example.major.R


import ViewModels.AuthViewModel
import android.content.Context
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.firebase.auth.GoogleAuthProvider
import androidx.compose.animation.animateColorAsState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import DataClass.Result
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    authViewModel: AuthViewModel,
    context: Context,
    onNavigateToSignUp: () -> Unit,
    onNavigateToHome: () -> Unit // Single navigation for successful login
) {
    val isLoggedIn by authViewModel.isUserLoggedIn.observeAsState()
    val systemUiController = rememberSystemUiController()
    val logoComposition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.animegreen2),
        cacheKey = "logoAnimation"
    )

    var isLogoVisible by remember { mutableStateOf(false) }
    val statusBarColor = MaterialTheme.colorScheme.background
    LaunchedEffect(true) {
        systemUiController.setStatusBarColor(
            color = statusBarColor,
            darkIcons = true
        )
    }
    val blackBack = Color(0xFF2E2E2E)
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val isLoading by authViewModel.isLoading.observeAsState(initial = false)
    val result by authViewModel.authResult.observeAsState()

    val emailPlaceholderColor by animateColorAsState(
        targetValue = if (email.isEmpty()) Color.Gray else Color(0xFF4CAF50)
    )
    val passwordPlaceholderColor by animateColorAsState(
        targetValue = if (password.isEmpty()) Color.Gray else Color(0xFF4CAF50)
    )
    LaunchedEffect(logoComposition) {
        if (logoComposition != null) {
            isLogoVisible = true
        }
    }



    if (isLoggedIn == true) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF4CAF50)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                val redirectionAnimation by rememberLottieComposition(
                    LottieCompositionSpec.RawRes(R.raw.loading)
                )
                LottieAnimation(
                    composition = redirectionAnimation,
                    iterations = LottieConstants.IterateForever,
                    modifier = Modifier.size(150.dp)
                )
            }
        }
        return
    }

    // Handle successful login - navigate to home screen
    LaunchedEffect(result) {
        if (result is Result.Success) {
            onNavigateToHome()
            authViewModel.clearAuthResult()
        }
    }

    Box(
        Modifier
            .fillMaxSize()
            .background(blackBack),
        contentAlignment = Alignment.TopCenter
    ) {

        LottieAnimation(
            composition = logoComposition,
            iterations = LottieConstants.IterateForever,
            modifier = Modifier
                .size(250.dp)
                .padding(bottom = 16.dp),
            speed = 0.8f,
            isPlaying = true
        )
        Column(
            Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(150.dp))

            Text(text = "Login",
                color = Color.White,
                modifier = Modifier
                    .padding(bottom = 25.dp)
                    .align(Alignment.Start),
                fontSize = 40.sp,
                fontWeight = FontWeight.SemiBold,
                lineHeight = 50.sp
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email", color = emailPlaceholderColor) },
                leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email Icon") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                singleLine = true,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = Color(0xFF4CAF50),
                    unfocusedBorderColor = Color.LightGray,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White
                )
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password", color = passwordPlaceholderColor) },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                singleLine = true,
                leadingIcon = {
                    val passwordAnimationComposition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.passwordanime4))
                    Box(
                        modifier = Modifier.size(34.dp)
                    ) {
                        LottieAnimation(
                            composition = passwordAnimationComposition,
                            iterations = LottieConstants.IterateForever,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                },
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = Color(0xFF4CAF50),
                    unfocusedBorderColor = Color.LightGray
                )
            )

            Button(
                onClick = { authViewModel.login(email, password) },
                enabled = !isLoading,
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
            ) {
                Text("LOGIN", color = Color.White, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(8.dp))

            // "OR Continue With" divider
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Divider(
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "OR Continue With",
                    style = MaterialTheme.typography.bodyMedium.copy(color = Color.White),
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Divider(
                    color = Color.White,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))



            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Don't have an account? Sign up.",
                modifier = Modifier.clickable { onNavigateToSignUp() },
                color = Color.White,
                textDecoration = TextDecoration.Underline,
            )
        }

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF4CAF50)),
                contentAlignment = Alignment.Center
            ) {
                val loadingComposition by rememberLottieComposition(LottieCompositionSpec.RawRes(R.raw.loading))
                LottieAnimation(
                    composition = loadingComposition,
                    iterations = LottieConstants.IterateForever,
                    modifier = Modifier.size(150.dp)
                )
            }
        }
    }
}


private fun handleGoogleSignIn(account: GoogleSignInAccount, authViewModel: AuthViewModel) {
    val credential = GoogleAuthProvider.getCredential(account.idToken, null)
    authViewModel.signInWithGoogle(credential)
}