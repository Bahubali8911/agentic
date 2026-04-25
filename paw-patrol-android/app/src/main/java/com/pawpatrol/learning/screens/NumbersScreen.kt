package com.pawpatrol.learning.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.pawpatrol.learning.model.PawCharacter
import com.pawpatrol.learning.ui.theme.*

private val numberColors = listOf(
    Color.Transparent,
    PawRed, PawOrange, PawYellow, PawGreen, PawBlue,
    PawPink, PawPurple, PawOrange, PawRed, PawBlue
)

private val numberWords = listOf(
    "", "One", "Two", "Three", "Four", "Five",
    "Six", "Seven", "Eight", "Nine", "Ten"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NumbersScreen(nav: NavController) {
    var current by remember { mutableIntStateOf(1) }
    var showCelebration by remember { mutableStateOf(false) }
    var celebChar by remember { mutableStateOf(PawCharacter.all.random()) }
    var celebMsg by remember { mutableStateOf("") }

    val scale by animateFloatAsState(
        targetValue = 1f, animationSpec = spring(dampingRatio = 0.5f), label = "scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(SkyTop, SkyBottom)))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TopAppBar(
                title = { Text("Numbers 1 – 10", fontWeight = FontWeight.Black) },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White
                )
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                // Number circle
                Box(
                    modifier = Modifier
                        .size(190.dp)
                        .background(Color.White, CircleShape)
                        .border(7.dp, numberColors[current], CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "$current",
                        fontSize = 110.sp,
                        fontWeight = FontWeight.Black,
                        color = numberColors[current]
                    )
                }

                Text(
                    numberWords[current],
                    fontSize = 44.sp, fontWeight = FontWeight.Black, color = Color.White
                )

                // Paw print counter
                Surface(
                    shape = RoundedCornerShape(22.dp),
                    color = Color.White.copy(alpha = 0.15f)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            "Count the paw prints! 🐾",
                            fontSize = 18.sp, fontWeight = FontWeight.SemiBold, color = Color.White
                        )
                        val rows = (current + 4) / 5
                        for (row in 0 until rows) {
                            val start = row * 5
                            val end = minOf(start + 5, current)
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                for (j in start until end) {
                                    AnimatedVisibility(
                                        visible = true,
                                        enter = scaleIn() + fadeIn()
                                    ) {
                                        Text("🐾", fontSize = 34.sp)
                                    }
                                }
                            }
                        }
                    }
                }

                // Navigation arrows
                Row(
                    horizontalArrangement = Arrangement.spacedBy(50.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilledIconButton(
                        onClick = { if (current > 1) current-- },
                        enabled = current > 1,
                        modifier = Modifier.size(72.dp),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = Color.White,
                            contentColor = PawBlue
                        )
                    ) { Text("◀", fontSize = 28.sp) }

                    FilledIconButton(
                        onClick = {
                            if (current < 10) {
                                current++
                                celebChar = PawCharacter.all.random()
                                celebMsg = celebChar.encouragements.random()
                                showCelebration = true
                            }
                        },
                        enabled = current < 10,
                        modifier = Modifier.size(72.dp),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = PawYellow,
                            contentColor = Color.Black
                        )
                    ) { Text("▶", fontSize = 28.sp) }
                }
            }
        }

        if (showCelebration) {
            CelebrationOverlay(celebChar, celebMsg) { showCelebration = false }
        }
    }
}
