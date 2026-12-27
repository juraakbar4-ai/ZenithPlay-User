
package com.zenithplay.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val DarkBackground = Color(0xFF101018)
private val CardBackground = Color(0xFF1C1B29)
private val Purple = Color(0xFF8B5CF6)
private val White = Color(0xFFFFFFFF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ZenithPlayApp()
        }
    }
}

@Composable
fun ZenithPlayApp() {
    var selectedCategory by remember { mutableStateOf("Semua") }
    var selectedTab by remember { mutableStateOf("Beranda") }

    val categories = listOf(
        "Semua", "Film", "Series", "Anime"
    )

    MaterialTheme {
        Scaffold(
            containerColor = DarkBackground,
            bottomBar = {
                NavigationBar(
                    containerColor = CardBackground
                ) {
                    listOf(
                        "Beranda", "Jelajahi", "Favorit", "Profil"
                    ).forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {
                                Text(
                                    when (tab) {
                                        "Beranda" -> "⌂"
                                        "Jelajahi" -> "⌕"
                                        "Favorit" -> "♡"
                                        else -> "♙"
                                    },
                                    fontSize = 22.sp
                                )
                            },
                            label = { Text(tab) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Purple,
                                selectedTextColor = Purple,
                                indicatorColor = Purple.copy(alpha = 0.15f),
                                unselectedTextColor = Color.LightGray
                            )
                        )
                    }
                }
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(DarkBackground)
                    .padding(padding)
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "ZENITHPLAY",
                            color = Purple,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            "Your Entertainment Universe",
                            color = Color.LightGray,
                            fontSize = 12.sp
                        )
                    }

                    Text(
                        "Z",
                        color = White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .background(
                                Purple,
                                RoundedCornerShape(14.dp)
                            )
                            .padding(12.dp)
                    )
                }

                Spacer(Modifier.height(28.dp))

                Text(
                    "Selamat Datang!",
                    color = White,
                    fontSize = 25.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Temukan hiburan favoritmu.",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(22.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Purple
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp)
                    ) {
                        Text(
                            "DUNIA HIBURANMU",
                            color = White,
                            fontSize = 12.sp
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            "Tonton. Nikmati.\nJelajahi.",
                            color = White,
                            fontSize = 27.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(16.dp))

                        Button(
                            onClick = {
                                selectedTab = "Jelajahi"
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = DarkBackground
                            )
                        ) {
                            Text(
                                "MULAI MENONTON",
                                color = White
                            )
                        }
                    }
                }

                Spacer(Modifier.height(26.dp))

                Text(
                    "Kategori",
                    color = White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(12.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(categories) { category ->
                        FilterChip(
                            selected = selectedCategory == category,
                            onClick = {
                                selectedCategory = category
                            },
                            label = { Text(category) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Purple,
                                selectedLabelColor = White,
                                labelColor = Color.LightGray
                            )
                        )
                    }
                }

                Spacer(Modifier.height(26.dp))

                Text(
                    "Koleksi ZenithPlay",
                    color = White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(14.dp))

                listOf(
                    "FILM PILIHAN" to "Jelajahi koleksi film",
                    "SERIES TERBARU" to "Temukan series favorit",
                    "ANIME FAVORIT" to "Nikmati dunia anime"
                ).forEach { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp)
                            .clickable {
                                selectedTab = "Jelajahi"
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = CardBackground
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp)
                        ) {
                            Text(
                                item.first,
                                color = Purple,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Spacer(Modifier.height(5.dp))
                            Text(
                                item.second,
                                color = Color.LightGray,
                                fontSize = 13.sp
                            )
                        }
                    }
                }

                Spacer(Modifier.weight(1f))

                HorizontalDivider(
                    color = Color.DarkGray
                )

                Spacer(Modifier.height(12.dp))

                Text(
                    "ZEN COINS     0 Coins",
                    color = Purple,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
