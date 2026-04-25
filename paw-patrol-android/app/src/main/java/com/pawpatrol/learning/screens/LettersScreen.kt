package com.pawpatrol.learning.screens

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.pawpatrol.learning.model.PawCharacter
import com.pawpatrol.learning.model.alphabet
import com.pawpatrol.learning.ui.theme.*
import androidx.compose.foundation.gestures.detectHorizontalDragGestures

private val cardColors = listOf(PawBlue, PawRed, PawGreen, PawOrange, PawPink, PawPurple)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LettersScreen(nav: NavController) {
    var index by remember { mutableIntStateOf(0) }
    var wordVisible by remember { mutableStateOf(false) }
    var showCelebration by remember { mutableStateOf(false) }
    var celebChar by remember { mutableStateOf(PawCharacter.all.random()) }
    var celebMsg by remember { mutableStateOf("") }

    val cardColor = cardColors[index % cardColors.size]
    val entry = alphabet[index]

    fun celebrate() {
        celebChar = PawCharacter.all.random()
        celebMsg = celebChar.encouragements.random()
        showCelebration = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(SkyTop, SkyBottom)))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TopAppBar(
                title = { Text("Letters A – Z", fontWeight = FontWeight.Black) },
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
                verticalArrangement = Arrangement.spacedBy(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Progress
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("Letter ${index + 1} of 26", fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
                        Text(entry.letter, fontSize = 18.sp, fontWeight = FontWeight.Black, color = PawYellow)
                    }
                    LinearProgressIndicator(
                        progress = { (index + 1) / 26f },
                        modifier = Modifier.fillMaxWidth().height(10.dp),
                        color = PawYellow,
                        trackColor = Color.White.copy(alpha = 0.25f)
                    )
                }

                // Letter card
                Surface(
                    onClick = { wordVisible = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    shape = RoundedCornerShape(32.dp),
                    color = Color.White,
                    border = BorderStroke(5.dp, cardColor),
                    shadowElevation = 12.dp
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize().padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(entry.letter, fontSize = 130.sp, fontWeight = FontWeight.Black, color = cardColor)

                        AnimatedVisibility(
                            visible = wordVisible,
                            enter = scaleIn() + fadeIn()
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(entry.emoji, fontSize = 56.sp)
                                Text(entry.word, fontSize = 28.sp, fontWeight = FontWeight.Black, color = cardColor)
                            }
                        }

                        if (!wordVisible) {
                            Text("Tap to see!", fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = Color.Gray)
                        }
                    }
                }

                // Nav arrows
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilledIconButton(
                        onClick = { if (index > 0) { index--; wordVisible = false } },
                        enabled = index > 0,
                        modifier = Modifier.size(64.dp),
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = Color.White, contentColor = PawBlue)
                    ) { Text("◀", fontSize = 26.sp) }

                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🐾 🐾 🐾", fontSize = 22.sp)
                        Text("Swipe or tap arrows", fontSize = 13.sp, color = Color.White.copy(alpha = 0.65f))
                    }

                    FilledIconButton(
                        onClick = {
                            if (index < 25) {
                                if (wordVisible) celebrate()
                                index++
                                wordVisible = false
                            }
                        },
                        enabled = index < 25,
                        modifier = Modifier.size(64.dp),
                        colors = IconButtonDefaults.filledIconButtonColors(containerColor = PawYellow, contentColor = Color.Black)
                    ) { Text("▶", fontSize = 26.sp) }
                }
            }
        }

        if (showCelebration) {
            CelebrationOverlay(celebChar, celebMsg) { showCelebration = false }
        }
    }
}
