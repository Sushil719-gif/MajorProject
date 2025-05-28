package Repository


import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import android.util.Log
import DataClass.Result
import DataClass.User

class UserRepository(
    private val auth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) {

    // Sign up method for new users
    suspend fun signUp(
        email: String,
        password: String,
        fullName: String,

    ): Result<Boolean> = try {
        // Create a new user in Firebase Authentication
        auth.createUserWithEmailAndPassword(email, password).await()

        // Create a User object with the specified role
        val user = User(
            id = email,
            FullName = fullName,
            email = email,

        )

        // Save the user to the main "users" collection
        saveUserToFirestore(user)


        Result.Success(true)
    } catch (e: Exception) {
        Result.Error(e)
    }

    private suspend fun saveUserToFirestore(user: User) {
        firestore.collection("users").document(user.email).set(user).await()
    }



    // Login method for existing users
    suspend fun login(email: String, password: String): Result<Boolean> = try {
        auth.signInWithEmailAndPassword(email, password).await()
        Result.Success(true)
    } catch (e: Exception) {
        Result.Error(e)
    }

    suspend fun getUserHomeLocation(): Result<Pair<Double, Double>> = try {
        val email = auth.currentUser?.email ?: throw Exception("User not authenticated")
        val documentSnapshot = firestore.collection("users").document(email).get().await()
        val homeLat = documentSnapshot.getDouble("homeLatitude")
        val homeLng = documentSnapshot.getDouble("homeLongitude")

        if (homeLat != null && homeLng != null) {
            Result.Success(Pair(homeLat, homeLng))
        } else {
            Result.Error(Exception("Home location not found"))
        }
    } catch (e: Exception) {
        Result.Error(e)
    }

    // Retrieve the currently authenticated user
    suspend fun getCurrentUser(): Result<User> = try {
        val email = auth.currentUser?.email ?: throw Exception("User not authenticated")
        val userDocument = firestore.collection("users").document(email).get().await()
        val user = userDocument.toObject(User::class.java)
        if (user != null) {
            Result.Success(user)
        } else {
            Result.Error(Exception("User data not found"))
        }
    } catch (e: Exception) {
        Result.Error(e)
    }

    // Check if the current user is logged in
    fun isUserLoggedIn(): Boolean {
        return auth.currentUser != null
    }

    // Log out the current user
    fun logout() {
        auth.signOut()
    }









    // Sign in with Google
    suspend fun signInWithGoogle(credential: com.google.firebase.auth.AuthCredential): Result<Boolean> {
        return try {
            auth.signInWithCredential(credential).await()
            Result.Success(true)
        } catch (e: Exception) {
            Result.Error(e, "Google Sign-In failed")
        }
    }
}
