package com.example.garicare.ui.theme.screens.car

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.garicare.data.CarViewModel
import com.example.garicare.models.Car
import com.example.garicare.navigation.ROUTE_EDIT_CAR

@Composable
fun CarDashboardScreen(
    navController: NavController,
    carViewModel: CarViewModel = viewModel()
) {
    val context = LocalContext.current

    // Fetch cars on first load
    LaunchedEffect(Unit) {
        carViewModel.fetchCars(context)
    }

    Scaffold(
        topBar = {
//            TopAppBar(
//                title = { Text("Car Dashboard") },
//                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = Color(0xFF1565C0),
//                    titleContentColor = Color.White
//                )
//
        }
    ) { padding ->
        if (carViewModel.cars.isEmpty()) {
            // Empty state
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFFE3F2FD), Color(0xFFBBDEFB))
                        )
                    )
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No cars found", style = MaterialTheme.typography.bodyLarge, color = Color.Gray)
            }
        } else {
            // List of dashboard cards
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFFE3F2FD), Color(0xFFBBDEFB))
                        )
                    )
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(carViewModel.cars) { car ->
                    CarDashboardCard(
                        navController = navController,
                        car = car,
                        onDelete = { carId ->
                            carViewModel.deleteCar(carId, context)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CarDashboardCard(
    navController: NavController,
    car: Car,
    onDelete: (String) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Confirm Delete") },
            text = { Text("Are you sure you want to delete this car?") },
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                    car.id?.let { onDelete(it) }
                }) {
                    Text("Yes", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .padding(18.dp)
        ) {
            Text(
                "🚗 ${car.make ?: "N/A"} ${car.model ?: ""}",
                style = MaterialTheme.typography.titleLarge,
                color = Color(0xFF0D47A1)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text("Owner: ${car.ownerName ?: "N/A"}", color = Color.DarkGray)
            Text("Plate No: ${car.noPlate ?: "N/A"}", color = Color.DarkGray)
            Text("Year: ${car.year ?: "N/A"}", color = Color.DarkGray)
            Text("Transmission: ${car.transmission ?: "N/A"}", color = Color.DarkGray)

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                OutlinedButton(
                    onClick = {
                        car.id?.let { id ->
                            navController.navigate("$ROUTE_EDIT_CAR/$id")
                        }
                    },
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Update", color = Color(0xFF1565C0))
                }
                Spacer(modifier = Modifier.width(12.dp))
                Button(
                    onClick = { showDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Delete", color = Color.White)
                }
            }
        }
    }
}
