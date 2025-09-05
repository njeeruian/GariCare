package com.example.garicare.data

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.navigation.NavController
import com.example.garicare.navigation.ROUTE_DASHBOARD_A
import com.example.garicare.navigation.ROUTE_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class AuthViewModel : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val dbRef = FirebaseDatabase.getInstance().getReference("Users")

    // --- Signup ---
    fun signup(
        email: String,
        password: String,
        confirmpassword: String,
        navController: NavController,
        context: Context
    ) {
        if (email.isBlank() || password.isBlank() || confirmpassword.isBlank()) {
            Toast.makeText(context, "Please fill all the fields", Toast.LENGTH_LONG).show()
            return
        }
        if (password != confirmpassword) {
            Toast.makeText(context, "Passwords do not match", Toast.LENGTH_LONG).show()
            return
        }

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val userId = auth.currentUser?.uid ?: return@addOnCompleteListener

                    // save only email + userId to database
                    val userMap = mapOf(
                        "userId" to userId,
                        "email" to email
                    )

                    saveUserToDatabase(userId, userMap, navController, context)
                } else {
                    Toast.makeText(
                        context,
                        task.exception?.message ?: "Registration failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // Save user to Firebase Realtime Database
    private fun saveUserToDatabase(
        userId: String,
        userMap: Map<String, Any>,
        navController: NavController,
        context: Context
    ) {
        dbRef.child(userId).setValue(userMap)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "User Registered successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_LOGIN) {
                        popUpTo(0)
                    }
                } else {
                    Toast.makeText(
                        context,
                        task.exception?.message ?: "Failed to save user",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    // --- Login ---
    fun login(
        email: String,
        password: String,
        navController: NavController,
        context: Context
    ) {
        if (email.isBlank() || password.isBlank()) {
            Toast.makeText(context, "Email and Password required", Toast.LENGTH_LONG).show()
            return
        }

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD_A) {
                        popUpTo(0)
                    }
                } else {
                    Toast.makeText(
                        context,
                        task.exception?.message ?: "Login failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }
}
