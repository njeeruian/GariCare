package com.example.registerscreen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.garicare.data.AuthViewModel
import com.example.garicare.data.CarViewModel
import com.example.garicare.navigation.ROUTE_LOGIN
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

@Composable
fun RegisterScreen(navController: NavController) {
    // --- State variables ---
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var make by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var chassisNo by remember { mutableStateOf("") }
    var noPlate by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var ownerName by remember { mutableStateOf("") }
    var transmission by remember { mutableStateOf("") }

    val context = LocalContext.current
    val authViewModel: AuthViewModel = viewModel()
    val carViewModel: CarViewModel = viewModel()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(65, 105, 225)), // Royal Blue background
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text(
                text = "Register Here",
                style = TextStyle(
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(bottom = 12.dp)
            )

            // --- User Fields ---
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(0.95f)
            )

            OutlinedTextField(
                value = phone,
                onValueChange = { phone = it },
                label = { Text("Phone Number") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                modifier = Modifier.fillMaxWidth(0.95f)
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                modifier = Modifier.fillMaxWidth(0.95f)
            )

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Create Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(0.95f)
            )

            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = { Text("Confirm Password") },
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(0.95f)
            )

            Spacer(modifier = Modifier.height(8.dp))

            // --- Car Fields ---
            OutlinedTextField(value = make, onValueChange = { make = it }, label = { Text("Car Make") }, modifier = Modifier.fillMaxWidth(0.95f))
            OutlinedTextField(value = model, onValueChange = { model = it }, label = { Text("Car Model") }, modifier = Modifier.fillMaxWidth(0.95f))
            OutlinedTextField(value = chassisNo, onValueChange = { chassisNo = it }, label = { Text("Chassis Number") }, modifier = Modifier.fillMaxWidth(0.95f))
            OutlinedTextField(value = noPlate, onValueChange = { noPlate = it }, label = { Text("Number Plate") }, modifier = Modifier.fillMaxWidth(0.95f))
            OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Year of Manufacture") }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth(0.95f))
            OutlinedTextField(value = ownerName, onValueChange = { ownerName = it }, label = { Text("Owner's Name") }, modifier = Modifier.fillMaxWidth(0.95f))
            OutlinedTextField(value = transmission, onValueChange = { transmission = it }, label = { Text("Transmission") }, modifier = Modifier.fillMaxWidth(0.95f))

            Spacer(modifier = Modifier.height(16.dp))

            // --- Register Button ---
            Button(
                onClick = {
                    // 🔹 Original logic remains untouched
                    if (password != confirmPassword) {
                        Toast.makeText(context, "Passwords don't match", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    if (email.isEmpty() || password.isEmpty() || name.isEmpty() ||
                        phone.isEmpty() || make.isEmpty() || noPlate.isEmpty()) {
                        Toast.makeText(context, "Please fill all required fields", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, password)
                        .addOnCompleteListener { task ->
                            if (task.isSuccessful) {
                                val userId = task.result?.user?.uid ?: ""
                                val database = FirebaseDatabase.getInstance()
                                val ref = database.getReference("cars").push()

                                val carData = hashMapOf(
                                    "name" to name,
                                    "phone" to phone,
                                    "email" to email,
                                    "make" to make,
                                    "model" to model,
                                    "chassisNo" to chassisNo,
                                    "noPlate" to noPlate,
                                    "year" to year,
                                    "ownerName" to ownerName,
                                    "transmission" to transmission,
                                    "userId" to userId
                                )

                                ref.setValue(carData)
                                    .addOnSuccessListener {
                                        Toast.makeText(context, "Registration successful", Toast.LENGTH_SHORT).show()
                                        navController.navigate(ROUTE_LOGIN)
                                    }
                                    .addOnFailureListener {
                                        Toast.makeText(context, "Failed to save car data", Toast.LENGTH_SHORT).show()
                                    }
                            } else {
                                Toast.makeText(context, "Registration failed: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                            }
                        }
                },
                modifier = Modifier
                    .fillMaxWidth(0.95f)
                    .height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50), // Green
                    contentColor = Color.White
                )
            ) {
                Text(text = "Register", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.height(10.dp))

            // --- Navigation to Login ---
            Row(horizontalArrangement = Arrangement.Center) {
                Text(text = "Already registered?", color = Color.White)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Login here",
                    color = Color.Yellow,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { navController.navigate(ROUTE_LOGIN) }
                )
            }
        }
    }
}

@Preview
@Composable
fun RegisterScreenPreview() {
    RegisterScreen(rememberNavController())
}
