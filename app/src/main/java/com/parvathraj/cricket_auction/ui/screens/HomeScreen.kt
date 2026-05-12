package com.parvathraj.cricket_auction.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.parvathraj.cricket_auction.ui.theme.PrimaryGold
import com.parvathraj.cricket_auction.ui.theme.SecondaryNeonGreen
import com.parvathraj.cricket_auction.ui.theme.SurfaceDark

@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        bottomBar = { BottomNavigationBar(navController) },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            item { HomeHeader() }
            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { WalletCard() }
            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { SectionHeader("Live Auctions", "View All") }
            item { LiveAuctionsRow(navController) }
            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { SectionHeader("Featured Players", "View All") }
            item { FeaturedPlayersRow(navController) }
        }
    }
}

@Composable
fun HomeHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Hello, Auctioneer!", color = Color.Gray, fontSize = 14.sp)
            Text("Dashboard", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
        IconButton(
            onClick = { },
            modifier = Modifier.background(SurfaceDark, RoundedCornerShape(12.dp))
        ) {
            Icon(Icons.Default.Notifications, contentDescription = null, tint = PrimaryGold)
        }
    }
}

@Composable
fun WalletCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = PrimaryGold),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Total Balance", color = Color.Black.copy(alpha = 0.7f), fontSize = 14.sp)
                Text("1,25,000 Coins", color = Color.Black, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
            }
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Add", color = PrimaryGold)
            }
        }
    }
}

@Composable
fun SectionHeader(title: String, action: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(title, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        Text(action, color = SecondaryNeonGreen, fontSize = 12.sp)
    }
    Spacer(modifier = Modifier.height(12.dp))
}

@Composable
fun LiveAuctionsRow(navController: NavController) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        items(3) {
            AuctionCard(navController)
        }
    }
}

@Composable
fun AuctionCard(navController: NavController) {
    Card(
        modifier = Modifier
            .width(280.dp)
            .clickable { navController.navigate("auction") },
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(Color.Red)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("LIVE", color = Color.Red, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text("IPL 2024 Mega Auction", color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Text("Current: Virat Kohli", color = Color.Gray, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("Highest Bid", color = Color.Gray, fontSize = 12.sp)
                    Text("15.5 Cr", color = SecondaryNeonGreen, fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = { navController.navigate("auction") },
                    colors = ButtonDefaults.buttonColors(containerColor = SecondaryNeonGreen),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text("Join", color = Color.Black, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun FeaturedPlayersRow(navController: NavController) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        items(5) {
            PlayerCircleItem()
        }
    }
}

@Composable
fun PlayerCircleItem() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(70.dp)
                .clip(RoundedCornerShape(35.dp))
                .background(SurfaceDark),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.Person, contentDescription = null, tint = PrimaryGold, modifier = Modifier.size(40.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Player Name", color = Color.White, fontSize = 12.sp)
    }
}

@Composable
fun BottomNavigationBar(navController: NavController) {
    NavigationBar(
        containerColor = SurfaceDark,
        contentColor = PrimaryGold
    ) {
        NavigationBarItem(
            icon = { Icon(Icons.Default.Home, contentDescription = null) },
            label = { Text("Home") },
            selected = true,
            onClick = { navController.navigate("home") },
            colors = NavigationBarItemDefaults.colors(
                selectedIconColor = PrimaryGold,
                unselectedIconColor = Color.Gray,
                selectedTextColor = PrimaryGold,
                unselectedTextColor = Color.Gray,
                indicatorColor = Color.Transparent
            )
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.List, contentDescription = null) },
            label = { Text("Players") },
            selected = false,
            onClick = { navController.navigate("players") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Star, contentDescription = null) },
            label = { Text("Teams") },
            selected = false,
            onClick = { navController.navigate("teams") }
        )
        NavigationBarItem(
            icon = { Icon(Icons.Default.Person, contentDescription = null) },
            label = { Text("Profile") },
            selected = false,
            onClick = { navController.navigate("profile") }
        )
    }
}
