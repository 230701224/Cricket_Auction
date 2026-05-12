package com.parvathraj.cricket_auction.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.parvathraj.cricket_auction.ui.theme.PrimaryGold
import com.parvathraj.cricket_auction.ui.theme.SecondaryNeonGreen
import com.parvathraj.cricket_auction.ui.theme.SurfaceDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamManagementScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Team", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        bottomBar = { BottomNavigationBar(navController) },
        containerColor = MaterialTheme.colorScheme.background,
        floatingActionButton = {
            FloatingActionButton(onClick = { }, containerColor = PrimaryGold) {
                Icon(Icons.Default.Add, contentDescription = null, tint = Color.Black)
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            TeamBudgetOverview()
            Spacer(modifier = Modifier.height(24.dp))
            Text("Purchased Players (5/15)", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(12.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(5) {
                    PurchasedPlayerItem()
                }
            }
        }
    }
}

@Composable
fun TeamBudgetOverview() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text("Remaining Budget", color = Color.Gray, fontSize = 14.sp)
            Text("₹45.50 Cr", color = PrimaryGold, fontSize = 32.sp, fontWeight = FontWeight.Black)
            Spacer(modifier = Modifier.height(16.dp))
            LinearProgressIndicator(
                progress = { 0.545f },
                modifier = Modifier.fillMaxWidth().height(8.dp).background(Color.Gray.copy(alpha = 0.2f), RoundedCornerShape(4.dp)),
                color = SecondaryNeonGreen,
                trackColor = Color.Transparent
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Spent: ₹54.5 Cr", color = Color.Gray, fontSize = 12.sp)
                Text("Total: ₹100.0 Cr", color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun PurchasedPlayerItem() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark.copy(alpha = 0.5f)),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(40.dp).background(PrimaryGold, RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text("VK", color = Color.Black, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Virat Kohli", color = Color.White, fontWeight = FontWeight.Bold)
                Text("Batsman", color = Color.Gray, fontSize = 12.sp)
            }
            Text("₹15.0 Cr", color = SecondaryNeonGreen, fontWeight = FontWeight.Bold)
        }
    }
}
