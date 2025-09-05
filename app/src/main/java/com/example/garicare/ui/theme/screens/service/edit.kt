package com.example.garicare.ui.theme.screens.service

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.garicare.data.ServiceViewModel

@Composable
fun EditServiceFormScreen(
    navController: NavController,
    serviceId: String,
    serviceViewModel: ServiceViewModel = viewModel()
) {
    val context = LocalContext.current
    val service = serviceViewModel.services.find { it.id == serviceId }

    if (service == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(65, 105, 225)),
            contentAlignment = Alignment.Center
        ) {
            Text("Service not found", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
        return
    }

    // Editable fields
    var dateOfService by remember { mutableStateOf(service.dateOfService) }
    var serviceType by remember { mutableStateOf(service.serviceType) }
    var mileage by remember { mutableStateOf(service.mileage) }
    var engineWork by remember { mutableStateOf(service.engineWork) }
    var brakeWork by remember { mutableStateOf(service.brakeWork) }
    var suspension by remember { mutableStateOf(service.suspension) }
    var tyres by remember { mutableStateOf(service.tyres) }
    var electrical by remember { mutableStateOf(service.electrical) }
    var notes by remember { mutableStateOf(service.notes) }
    var nextServiceDate by remember { mutableStateOf(service.nextServiceDate) }
    var nextServiceReason by remember { mutableStateOf(service.nextServiceReason) }
    var mechanic by remember { mutableStateOf(service.mechanic) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(65, 105, 225))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Edit Service",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        val fieldModifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)

        val fieldShape = RoundedCornerShape(14.dp)

        OutlinedTextField(
            value = serviceType,
            onValueChange = { serviceType = it },
            label = { Text("Service Type") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = dateOfService,
            onValueChange = { dateOfService = it },
            label = { Text("Date of Service") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = mileage,
            onValueChange = { mileage = it },
            label = { Text("Mileage") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = mechanic,
            onValueChange = { mechanic = it },
            label = { Text("Mechanic") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = nextServiceDate,
            onValueChange = { nextServiceDate = it },
            label = { Text("Next Service Date") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = nextServiceReason,
            onValueChange = { nextServiceReason = it },
            label = { Text("Next Service Reason") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = engineWork,
            onValueChange = { engineWork = it },
            label = { Text("Engine Work") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = brakeWork,
            onValueChange = { brakeWork = it },
            label = { Text("Brake Work") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = suspension,
            onValueChange = { suspension = it },
            label = { Text("Suspension") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = tyres,
            onValueChange = { tyres = it },
            label = { Text("Tyres") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = electrical,
            onValueChange = { electrical = it },
            label = { Text("Electrical") },
            modifier = fieldModifier,
            shape = fieldShape
        )

        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            label = { Text("Notes") },
            modifier = fieldModifier.height(100.dp),
            shape = fieldShape,
            maxLines = 4
        )

        Button(
            onClick = {
                serviceViewModel.updateService(
                    serviceId = serviceId,
                    dateOfService = dateOfService,
                    serviceType = serviceType,
                    mileage = mileage,
                    engineWork = engineWork,
                    brakeWork = brakeWork,
                    suspension = suspension,
                    tyres = tyres,
                    electrical = electrical,
                    notes = notes,
                    nextServiceDate = nextServiceDate,
                    nextServiceReason = nextServiceReason,
                    mechanic = mechanic,
                    context = context,
                    navController = navController
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Update Service", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun EditServiceFormScreenPreview() {
    EditServiceFormScreen(rememberNavController(), serviceId = "dummyId")
}
