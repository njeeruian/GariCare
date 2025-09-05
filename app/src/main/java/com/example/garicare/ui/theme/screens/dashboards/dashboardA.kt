package com.example.garicare.ui.theme.screens.dashboard

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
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
import com.example.garicare.navigation.ROUTE_ADD_CAR
import com.example.garicare.navigation.ROUTE_VIEW_CAR
import com.example.garicare.navigation.ROUTE_VIEW_SERVICE
import com.example.garicare.navigation.ROUTE_DASHBOARD_B

@Composable
fun DashboardScreenA(
    navController: NavController,
    otpViewModel: OtpViewModel = viewModel()
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFE3F2FD), Color(0xFFBBDEFB))
                )
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Row with Car Details + Generate OTP
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                DashboardCard(
                    onClick = { navController.navigate(ROUTE_VIEW_CAR) },
                    title = "Car Details",
                    modifier = Modifier.weight(1f)
                )

                GenerateCodeCard(
                    modifier = Modifier.weight(1f),
                    otpViewModel = otpViewModel
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            DashboardCard(
                onClick = { navController.navigate(ROUTE_VIEW_SERVICE) },
                title = "Service Report",
                modifier = Modifier.fillMaxWidth(0.7f)
            )

            Spacer(modifier = Modifier.height(12.dp))

            DashboardCard(
                onClick = { navController.navigate(ROUTE_ADD_CAR) },
                title = "Add Car",
                modifier = Modifier.fillMaxWidth(0.7f)
            )
        }

        // Bottom buttons row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = {
                    val url = "https://online.liaisongroup.net/?gad_source=1&gad_campaignid=21856420030&gclid=CjwKCAjwlOrFBhBaEiwAw4bYDa8il4y-lce1lY01NjUDTtBcTyjuBHt1GXiaeLQsVcXpXYOAFRVI-hoCCm4QAvD_BwE "
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text("Insurance", color = Color(0xFF1565C0), fontWeight = FontWeight.Bold)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {
                    val url = "https://jiji.co.ke"
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.weight(1f)
            ) {
                Text("Buy/Sell Car", color = Color(0xFF1565C0), fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun DashboardCard(
    title: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = modifier
            .height(100.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0D47A1)
            )
        }
    }
}

@Composable
fun GenerateCodeCard(
    modifier: Modifier = Modifier,
    otpViewModel: OtpViewModel = viewModel()
) {
    val context = LocalContext.current

    Card(
        modifier = modifier.height(120.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Button(
                onClick = { otpViewModel.generateOtp(context) },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Generate Code", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashboardScreenAPreview() {
    val navController = rememberNavController()
    DashboardScreenA(navController)
}
