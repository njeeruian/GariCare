package com.example.garicare.ui.theme.screens.car

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.database.FirebaseDatabase

@Composable
fun AddCarScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var make by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var chassisNo by remember { mutableStateOf("") }
    var noPlate by remember { mutableStateOf("") }
    var year by remember { mutableStateOf("") }
    var ownerName by remember { mutableStateOf("") }
    var transmission by remember { mutableStateOf("") }

    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background) // ✅ unified theme background
            .padding(16.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            shape = MaterialTheme.shapes.large,
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Title
                Text(
                    text = "Add Car",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(16.dp))

                val fieldModifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp)

                // Input fields
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium, keyboardOptions = KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Phone))
                OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium, keyboardOptions = KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Email))
                OutlinedTextField(value = make, onValueChange = { make = it }, label = { Text("Make") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                OutlinedTextField(value = model, onValueChange = { model = it }, label = { Text("Model") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                OutlinedTextField(value = chassisNo, onValueChange = { chassisNo = it }, label = { Text("Chassis No") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                OutlinedTextField(value = noPlate, onValueChange = { noPlate = it }, label = { Text("Number Plate") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Year") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                OutlinedTextField(value = ownerName, onValueChange = { ownerName = it }, label = { Text("Owner Name") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                OutlinedTextField(value = transmission, onValueChange = { transmission = it }, label = { Text("Transmission") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)

                Spacer(modifier = Modifier.height(20.dp))

                // Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    OutlinedButton(
                        onClick = { navController.popBackStack() },
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.width(140.dp)
                    ) {
                        Text("Go Back", color = MaterialTheme.colorScheme.onSurface)
                    }

                    Button(
                        onClick = {
                            val database = FirebaseDatabase.getInstance()
                            val ref = database.getReference("Cars").push()

                            val newCar = hashMapOf(
                                "name" to name,
                                "phone" to phone,
                                "email" to email,
                                "make" to make,
                                "model" to model,
                                "chassisNo" to chassisNo,
                                "noPlate" to noPlate,
                                "year" to year,
                                "ownerName" to ownerName,
                                "transmission" to transmission
                            )

                            ref.setValue(newCar)
                                .addOnSuccessListener {
                                    Toast.makeText(context, "Car added successfully", Toast.LENGTH_SHORT).show()
                                    navController.popBackStack()
                                }
                                .addOnFailureListener {
                                    Toast.makeText(context, "Failed to add car", Toast.LENGTH_SHORT).show()
                                }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                        shape = MaterialTheme.shapes.medium,
                        modifier = Modifier.width(140.dp)
                    ) {
                        Text("Save", color = MaterialTheme.colorScheme.onSecondary)
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))
            }
        }
    }
}
