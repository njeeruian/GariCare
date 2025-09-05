package com.example.garicare.ui.theme.screens.service

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.garicare.data.ServiceViewModel
import com.example.garicare.models.Service

@Composable
fun ServiceListScreen(
    navController: NavController,
    serviceViewModel: ServiceViewModel = viewModel()
) {
    val services = serviceViewModel.services

    if (services.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(65, 105, 225)),
            contentAlignment = androidx.compose.ui.Alignment.Center
        ) {
            Text(
                text = "No services found",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(65, 105, 225)),
            contentPadding = PaddingValues(vertical = 16.dp, horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(services) { service ->
                ServiceCard(
                    navController = navController,
                    service = service,
                    onDelete = { serviceId ->
                        serviceViewModel.deleteService(serviceId, navController.context)
                    }
                )
            }
        }
    }
}

@Composable
fun ServiceCard(
    navController: NavController,
    service: Service,
    onDelete: (String) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Confirm Delete") },
            text = { Text("Are you sure you want to delete this service record?") },
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                    service.id.let { onDelete(it) }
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
            .clip(RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Column(
            modifier = Modifier
                .background(Color.White)
                .padding(16.dp)
        ) {
            Text(
                text = "Service Type: ${service.serviceType}",
                style = MaterialTheme.typography.titleMedium,
                color = Color(65, 105, 225),
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text("Date: ${service.dateOfService}")
            Text("Mileage: ${service.mileage} km")
            Text("Mechanic: ${service.mechanic}")
            Text("Next Service: ${service.nextServiceDate} (${service.nextServiceReason})")
            Text("Engine Work: ${service.engineWork}")
            Text("Brake Work: ${service.brakeWork}")
            Text("Suspension: ${service.suspension}")
            Text("Tyres: ${service.tyres}")
            Text("Electrical: ${service.electrical}")
            Text("Notes: ${service.notes}")

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(
                    onClick = {
                        navController.navigate("${com.example.garicare.navigation.ROUTE_EDIT_SERVICE}/${service.id}")
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = Color(65, 105, 225))
                ) {
                    Text("Update", fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.width(8.dp))
                TextButton(
                    onClick = { showDialog = true },
                    colors = ButtonDefaults.textButtonColors(contentColor = Color(0xFFD32F2F))
                ) {
                    Text("Delete", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
