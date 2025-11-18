package com.example.myapplication.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class HealthTip(
    val title: String,
    val description: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HealthTipsScreen() {
    val healthTips = listOf(
        HealthTip(
            "Stay Hydrated",
            "Drink at least 8 glasses of water daily to maintain proper body function and support your immune system.",
            Icons.Default.WaterDrop
        ),
        HealthTip(
            "Regular Exercise",
            "Aim for at least 30 minutes of moderate exercise most days of the week to boost your health.",
            Icons.Default.FitnessCenter
        ),
        HealthTip(
            "Balanced Diet",
            "Eat a variety of fruits, vegetables, whole grains, and lean proteins for optimal nutrition.",
            Icons.Default.Restaurant
        ),
        HealthTip(
            "Adequate Sleep",
            "Get 7-9 hours of quality sleep each night to support physical and mental health.",
            Icons.Default.Bedtime
        ),
        HealthTip(
            "Wash Hands",
            "Regular handwashing with soap and water helps prevent the spread of germs and diseases.",
            Icons.Default.CleaningServices
        ),
        HealthTip(
            "Regular Checkups",
            "Schedule regular health checkups with your doctor to catch potential issues early.",
            Icons.Default.LocalHospital
        ),
        HealthTip(
            "Manage Stress",
            "Practice stress-reduction techniques like meditation, deep breathing, or yoga.",
            Icons.Default.SelfImprovement
        ),
        HealthTip(
            "Vaccinations",
            "Stay up to date with recommended vaccinations to protect yourself and others.",
            Icons.Default.Vaccines
        )
    )
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Health Tips",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Text(
                text = "Simple tips to maintain good health",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        
        items(healthTips) { tip ->
            HealthTipCard(tip = tip)
        }
    }
}

@Composable
fun HealthTipCard(tip: HealthTip) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = tip.icon,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = tip.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = tip.description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

