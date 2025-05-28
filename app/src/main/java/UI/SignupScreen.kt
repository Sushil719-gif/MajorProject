package UI

import DataClass.Result
import androidx.compose.ui.platform.LocalContext
import ViewModels.AuthViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.major.R

import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignupScreen(
    authViewModel: AuthViewModel,
    onNavigateToLogin: () -> Unit
) {
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var pinCode by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var statusstate by remember { mutableStateOf("") }

    var district by remember { mutableStateOf("") }
    var state by remember { mutableStateOf("") }
    var credits by remember { mutableStateOf("0") }
    val isLoading by authViewModel.isLoading.observeAsState(initial = false)

    var expandedRole by remember { mutableStateOf(false) }
    var selectedRole by remember { mutableStateOf("") }
    val roleOptions = listOf("Citizen", "Municipal Corporation", "NGO")

    val authResult by authViewModel.authResult.observeAsState()
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current

    // For PIN code loading state
    var isLoadingPinData by remember { mutableStateOf(false) }
    var pinCodeError by remember { mutableStateOf("") }
    val coroutineScope = rememberCoroutineScope()
    var pinCodeLookupJob: Job? = null

    // Dark background color to match login screen
    val backgroundColor = Color(0xFF333333)
    val buttonColor = Color(0xFF4CAF50) // Green button

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor),
        contentAlignment = Alignment.Center
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight()
                .padding(vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                // Simple bicycle icon or animation would go here
                Text(
                    "Sign Up",
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(bottom = 30.dp)
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Full Name Field
                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    placeholder = { Text("Full Name") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = "Person Icon", tint = Color.White) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedTextColor = Color.White,
                        focusedPlaceholderColor = Color.White.copy(alpha = 0.6f),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.4f),
                        focusedBorderColor = buttonColor,
                        cursorColor = buttonColor,
                        containerColor = Color(0xFF444444)
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Email Field
                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    placeholder = { Text("Email") },
                    leadingIcon = { Icon(Icons.Default.Email, contentDescription = "Email Icon", tint = Color.White) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedTextColor = Color.White,
                        focusedPlaceholderColor = Color.White.copy(alpha = 0.6f),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.4f),
                        focusedBorderColor = buttonColor,
                        cursorColor = buttonColor,
                        containerColor = Color(0xFF444444)
                    ),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                )
                Spacer(modifier = Modifier.height(8.dp))

                // Password Field
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    placeholder = { Text("Password") },
                    leadingIcon = { Icon(Icons.Default.Lock, contentDescription = "Password Icon", tint = Color.White) },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.outlinedTextFieldColors(
                        focusedTextColor = Color.White,
                        focusedPlaceholderColor = Color.White.copy(alpha = 0.6f),
                        unfocusedBorderColor = Color.White.copy(alpha = 0.4f),
                        focusedBorderColor = buttonColor,
                        cursorColor = buttonColor,
                        containerColor = Color(0xFF444444)
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))



                Spacer(modifier = Modifier.height(8.dp))



                Button(
                    onClick = {
                        focusManager.clearFocus()

                        authViewModel.signUp(
                            email, password, fullName
                        )
                        email=""
                        password=""
                        fullName=""
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
                ) {
                    Text(
                        "SIGN UP",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Display Auth Result
                authResult?.let { result ->
                    val feedbackColor = when (result) {
                        is Result.Success -> Color.Green
                        is Result.Error -> Color.Red
                        else -> Color.Gray
                    }
                    Text(
                        text = when (result) {
                            is Result.Success -> "Registration successful"
                            is Result.Error -> "Registration failed: ${result.message}"
                            else -> "Loading..."
                        },
                        color = feedbackColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }


                Text(
                    "Already have an account? Sign in",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    textDecoration = TextDecoration.Underline,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .clickable {
                            authViewModel.clearAllAuthStates()
                            onNavigateToLogin()
                        }
                        .padding(vertical = 16.dp)
                        .fillMaxWidth()
                )
            }
        }
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFF4CAF50)

                    ),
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