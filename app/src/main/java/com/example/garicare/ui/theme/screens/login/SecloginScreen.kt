package com.example.garicare.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.garicare.data.OtpViewModel
import com.example.garicare.navigation.ROUTE_LOGIN

@Composable
fun SecondaryloginScreen(
    navController: NavController,
    otpViewModel: OtpViewModel = viewModel()
) {
    var code by remember { mutableStateOf("") }
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF4169E1)), // Royal Blue
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Title
            Text(
                text = "SECONDARY LOGIN",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            // Code input
            OutlinedTextField(
                value = code,
                onValueChange = { code = it },
                label = { Text("Enter Code") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(0.9f)
            )

            // Login button
            Button(
                onClick = {
                    otpViewModel.validateOtp(code, navController, context)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50)),
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .height(50.dp)
            ) {
                Text(text = "LOG IN", fontSize = 18.sp, color = Color.White)
            }

            // Back to main login
            Text(
                text = "Go back to log in screen",
                color = Color.Yellow,
                fontSize = 14.sp,
                modifier = Modifier.clickable {
                    navController.navigate(ROUTE_LOGIN)
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SecondaryLoginScreenPreview() {
    SecondaryloginScreen(rememberNavController())
}
