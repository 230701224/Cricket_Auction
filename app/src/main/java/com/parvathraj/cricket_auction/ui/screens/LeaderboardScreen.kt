package com.parvathraj.cricket_auction.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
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
fun LeaderboardScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Leaderboard", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Black)
            )
        },
        bottomBar = { BottomNavigationBar(navController) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                LeaderboardHeader()
            }
            itemsIndexed(List(10) { "Team ${it + 1}" }) { index, teamName ->
                LeaderboardItem(index + 1, teamName)
            }
        }
    }
}

@Composable
fun LeaderboardHeader() {
    Card(
        modifier = Modifier.fillMaxWidth().height(150.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryGold),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Your Rank", color = Color.Black.copy(alpha = 0.7f), fontSize = 14.sp)
            Text("#4", color = Color.Black, fontSize = 48.sp, fontWeight = FontWeight.Black)
            Text("Top 5% of all players", color = Color.Black.copy(alpha = 0.7f), fontSize = 12.sp)
        }
    }
}

@Composable
fun LeaderboardItem(rank: Int, teamName: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = rank.toString(),
                color = if (rank <= 3) PrimaryGold else Color.Gray,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                modifier = Modifier.width(30.dp)
            )
            Box(
                modifier = Modifier.size(36.dp).background(Color.Gray.copy(alpha = 0.2f), RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ) {
                Text(teamName.take(1), color = Color.White)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(teamName, color = Color.White, modifier = Modifier.weight(1f))
            Text("4500 Pts", color = SecondaryNeonGreen, fontWeight = FontWeight.Bold)
        }
    }
}
