package com.parvathraj.cricket_auction.data.model

data class Player(
    val id: Int,
    val name: String,
    val role: String, // Batsman, Bowler, All-rounder, Wicket-keeper
    val basePrice: Double,
    val soldPrice: Double = 0.0,
    val imageUrl: String,
    val stats: PlayerStats,
    val status: PlayerStatus = PlayerStatus.UPCOMING,
    val highestBidder: String? = null
)

data class PlayerStats(
    val matches: Int,
    val runs: Int = 0,
    val wickets: Int = 0,
    val strikeRate: Double = 0.0,
    val average: Double = 0.0
)

enum class PlayerStatus {
    UPCOMING, LIVE, SOLD, UNSOLD
}

data class Team(
    val id: Int,
    val name: String,
    val owner: String,
    val budget: Double = 100.0, // in Crores
    val players: List<Player> = emptyList()
)

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val walletBalance: Double = 1000.0 // virtual coins
)
