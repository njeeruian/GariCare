package com.example.garicare.data

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.garicare.navigation.ROUTE_DASHBOARD_B
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

class OtpViewModel : ViewModel() {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val dbRef = FirebaseDatabase.getInstance().getReference("OtpCodes")

    // --- Generate OTP and store with 12h expiry ---
    fun generateOtp(context: Context) {
        viewModelScope.launch {
            val userId = auth.currentUser?.uid ?: return@launch
            val code = (100000..999999).random().toString()
            val expiryTime = System.currentTimeMillis() + 12 * 60 * 60 * 1000 // 12 hours

            val otpData = mapOf(
                "code" to code,
                "expiry" to expiryTime
            )

            try {
                dbRef.child(userId).setValue(otpData).await()
                Toast.makeText(context, "OTP Generated: $code", Toast.LENGTH_LONG).show()
            } catch (e: Exception) {
                Toast.makeText(context, "Failed: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }

    // --- Validate OTP ---
    fun validateOtp(inputCode: String, navController: NavController, context: Context) {
        viewModelScope.launch {
            val userId = auth.currentUser?.uid ?: return@launch
            try {
                val snapshot = dbRef.child(userId).get().await()
                val storedCode = snapshot.child("code").getValue(String::class.java)
                val expiryTime = snapshot.child("expiry").getValue(Long::class.java) ?: 0L

                if (storedCode == null) {
                    Toast.makeText(context, "No OTP found", Toast.LENGTH_LONG).show()
                    return@launch
                }

                if (System.currentTimeMillis() > expiryTime) {
                    Toast.makeText(context, "OTP Expired", Toast.LENGTH_LONG).show()
                    return@launch
                }

                if (inputCode == storedCode) {
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD_B) {
                        popUpTo(0)
                    }
                } else {
                    Toast.makeText(context, "Invalid OTP", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(context, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
