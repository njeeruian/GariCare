package com.example.garicare.ui.theme.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.garicare.navigation.ROUTE_DASHBOARD_A
import com.example.garicare.navigation.ROUTE_SERVICE_FORM

@Composable
fun DashboardScreenB(
    navController: NavController
) {
    val serviceDataList = remember {
        mutableStateListOf(
            mapOf(
                "Date of Service" to "2025-08-20",
                "Service Type" to "Full Service",
                "Mileage (km)" to "120000",
                "Engine Work" to "Changed Oil",
                "Brake Work" to "Replaced Pads",
                "Suspension" to "Checked",
                "Tyres/Wheels" to "Rotated",
                "Electrical" to "Battery Checked",
                "Notes" to "All good",
                "Next Service Date" to "2026-02-20",
                "Next Service Reason" to "Routine Check",
                "Mechanic" to "John Doe"
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1565C0))
            .padding(16.dp)
    ) {
        Text(
            text = "SERVICE DATA",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Add new service data button
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    onClick = { navController.navigate(ROUTE_SERVICE_FORM) }
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("➕ Add New Data", color = Color(0xFF1565C0), fontWeight = FontWeight.Bold)
                    }
                }
            }

            // Display service data
            items(serviceDataList.size) { index ->
                val service = serviceDataList[index]
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(6.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxWidth()
                    ) {
                        service.forEach { (key, value) ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 2.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = key, fontWeight = FontWeight.SemiBold)
                                Text(text = value)
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "DELETE",
                                color = Color.Red,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable {
                                    serviceDataList.removeAt(index) // remove from state
                                }
                            )
                            Text(
                                text = "UPDATE",
                                color = Color(0xFF2E7D32),
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.clickable {
                                    // Navigate to form (with service data id/index)
                                    navController.navigate("$ROUTE_SERVICE_FORM/$index")
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenBPreview() {
    val navController = rememberNavController()
    DashboardScreenB(navController)
}
