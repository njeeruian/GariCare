package com.example.garicare.ui.theme.screens.car

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.garicare.data.CarViewModel
import com.example.garicare.models.Car

@Composable
fun UpdateCarScreen(
    navController: NavController,
    carId: String,
    carViewModel: CarViewModel = viewModel()
) {
    val context = LocalContext.current
    var car by remember { mutableStateOf<Car?>(null) }

    // Fetch car details once
    LaunchedEffect(carId) {
        carViewModel.getCarById(carId) { fetchedCar ->
            car = fetchedCar
        }
    }

    if (car == null) {
        // Loading state
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        }
    } else {
        // Form state variables
        var name by remember { mutableStateOf(car?.name ?: "") }
        var phone by remember { mutableStateOf(car?.phone ?: "") }
        var email by remember { mutableStateOf(car?.email ?: "") }
        var make by remember { mutableStateOf(car?.make ?: "") }
        var model by remember { mutableStateOf(car?.model ?: "") }
        var chassisNo by remember { mutableStateOf(car?.chassisNo ?: "") }
        var noPlate by remember { mutableStateOf(car?.noPlate ?: "") }
        var year by remember { mutableStateOf(car?.year ?: "") }
        var ownerName by remember { mutableStateOf(car?.ownerName ?: "") }
        var transmission by remember { mutableStateOf(car?.transmission ?: "") }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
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
                        text = "Edit Car",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Field style modifiers
                    val fieldModifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)

                    // Text fields
                    OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                    OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                    OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                    OutlinedTextField(value = make, onValueChange = { make = it }, label = { Text("Make") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                    OutlinedTextField(value = model, onValueChange = { model = it }, label = { Text("Model") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                    OutlinedTextField(value = chassisNo, onValueChange = { chassisNo = it }, label = { Text("Chassis No") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                    OutlinedTextField(value = noPlate, onValueChange = { noPlate = it }, label = { Text("Number Plate") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                    OutlinedTextField(value = year, onValueChange = { year = it }, label = { Text("Year") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                    OutlinedTextField(value = ownerName, onValueChange = { ownerName = it }, label = { Text("Owner Name") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)
                    OutlinedTextField(value = transmission, onValueChange = { transmission = it }, label = { Text("Transmission") }, modifier = fieldModifier, shape = MaterialTheme.shapes.medium)

                    Spacer(modifier = Modifier.height(20.dp))

                    // Action buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        OutlinedButton(
                            onClick = { navController.popBackStack() },
                            shape = MaterialTheme.shapes.medium,
                            modifier = Modifier.width(140.dp)
                        ) {
                            Text("Cancel", color = MaterialTheme.colorScheme.onSurface)
                        }

                        Button(
                            onClick = {
                                val updatedCar = Car(
                                    id = carId,
                                    name = name,
                                    phone = phone,
                                    email = email,
                                    make = make,
                                    model = model,
                                    chassisNo = chassisNo,
                                    noPlate = noPlate,
                                    year = year,
                                    ownerName = ownerName,
                                    transmission = transmission
                                )
                                carViewModel.updateCar(updatedCar, context) {
                                    Toast.makeText(context, "Car updated successfully", Toast.LENGTH_SHORT).show()
                                    navController.popBackStack()
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                            shape = MaterialTheme.shapes.medium,
                            modifier = Modifier.width(140.dp)
                        ) {
                            Text("Save", color = MaterialTheme.colorScheme.onSecondary)
                        }
                    }
                }
            }
        }
    }
}
