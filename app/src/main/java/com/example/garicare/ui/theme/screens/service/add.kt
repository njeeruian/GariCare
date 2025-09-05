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
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.tooling.preview.Preview
import com.example.garicare.data.ServiceViewModel

@Composable
fun ServiceFormScreen(
    navController: NavController,
    serviceViewModel: ServiceViewModel = viewModel()
) {
    var dateOfService by remember { mutableStateOf("") }
    var serviceType by remember { mutableStateOf("") }
    var mileage by remember { mutableStateOf("") }
    var engineWork by remember { mutableStateOf("") }
    var brakeWork by remember { mutableStateOf("") }
    var suspension by remember { mutableStateOf("") }
    var tyres by remember { mutableStateOf("") }
    var electrical by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var nextServiceDate by remember { mutableStateOf("") }
    var nextServiceReason by remember { mutableStateOf("") }
    var mechanic by remember { mutableStateOf("") }

    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(65, 105, 225)) // royal blue background
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Car Service Form",
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(16.dp))

            val fieldModifier = Modifier
                .fillMaxWidth(0.95f)
                .padding(vertical = 6.dp)

            val fieldShape = RoundedCornerShape(14.dp)

            OutlinedTextField(
                value = dateOfService,
                onValueChange = { dateOfService = it },
                label = { Text("Date of Service") },
                modifier = fieldModifier,
                shape = fieldShape
            )

            OutlinedTextField(
                value = serviceType,
                onValueChange = { serviceType = it },
                label = { Text("Service Type") },
                modifier = fieldModifier,
                shape = fieldShape
            )

            OutlinedTextField(
                value = mileage,
                onValueChange = { mileage = it },
                label = { Text("Mileage (km)") },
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
                label = { Text("Tyres/Wheels") },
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
                value = mechanic,
                onValueChange = { mechanic = it },
                label = { Text("Mechanic") },
                modifier = fieldModifier,
                shape = fieldShape
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = { navController.popBackStack() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFEB3B)), // yellow
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.width(140.dp)
                ) {
                    Text("Go Back", color = Color.Black, fontWeight = FontWeight.Bold)
                }

                Button(
                    onClick = {
                        serviceViewModel.saveService(
                            dateOfService,
                            serviceType,
                            mileage,
                            engineWork,
                            brakeWork,
                            suspension,
                            tyres,
                            electrical,
                            notes,
                            nextServiceDate,
                            nextServiceReason,
                            mechanic,
                            context,
                            navController
                        )
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)), // green
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.width(140.dp)
                ) {
                    Text("Save", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ServiceFormScreenPreview() {
    ServiceFormScreen(rememberNavController())
}
