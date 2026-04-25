package com.pawpatrol.learning.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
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
import com.pawpatrol.learning.model.MathQuestion
import com.pawpatrol.learning.model.PawCharacter
import com.pawpatrol.learning.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MathScreen(nav: NavController) {
    var question by remember { mutableStateOf(MathQuestion.random()) }
    var selected by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var qNum by remember { mutableIntStateOf(1) }
    var showCelebration by remember { mutableStateOf(false) }
    var celebChar by remember { mutableStateOf(PawCharacter.all.random()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(SkyTop, SkyBottom)))
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TopAppBar(
                title = { Text("Math", fontWeight = FontWeight.Black) },
                navigationIcon = {
                    IconButton(onClick = { nav.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, null, tint = Color.White)
                    }
                },
                actions = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(end = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("⭐ $score", fontSize = 20.sp, fontWeight = FontWeight.Black, color = PawYellow)
                        Text("Q$qNum", fontSize = 16.sp, color = Color.White.copy(alpha = 0.75f))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Transparent,
                    titleContentColor = Color.White
                )
            )

            Column(
                modifier = Modifier.fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Question card
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(26.dp),
                    color = Color.White.copy(alpha = 0.15f)
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text("What is", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            NumberBadge(question.num1, PawBlue)
                            Text("+", fontSize = 52.sp, fontWeight = FontWeight.Black, color = Color.White)
                            NumberBadge(question.num2, PawRed)
                            Text("=", fontSize = 52.sp, fontWeight = FontWeight.Black, color = Color.White)
                            Text("?", fontSize = 60.sp, fontWeight = FontWeight.Black, color = PawYellow)
                        }
                        // Visual hint
                        Row(horizontalArrangement = Arrangement.spacedBy(20.dp)) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Row { repeat(question.num1) { Text("🐾", fontSize = 20.sp) } }
                                Text("${question.num1}", fontSize = 13.sp, color = Color.White.copy(alpha = 0.7f))
                            }
                            Text("+", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Row { repeat(question.num2) { Text("⭐", fontSize = 20.sp) } }
                                Text("${question.num2}", fontSize = 13.sp, color = Color.White.copy(alpha = 0.7f))
                            }
                        }
                    }
                }

                // Answer grid 2×2
                val answers = remember(question) { question.allAnswers }
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    for (row in 0..1) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            for (col in 0..1) {
                                val answer = answers.getOrNull(row * 2 + col) ?: break
                                val state = when {
                                    selected == null -> AnswerState.Idle
                                    answer == question.answer -> AnswerState.Correct
                                    answer == selected -> AnswerState.Wrong
                                    else -> AnswerState.Idle
                                }
                                AnswerTile(
                                    number = answer,
                                    state = state,
                                    modifier = Modifier.weight(1f),
                                    enabled = selected == null
                                ) {
                                    selected = answer
                                    if (answer == question.answer) {
                                        score++
                                        celebChar = PawCharacter.all.random()
                                        showCelebration = true
                                    }
                                }
                            }
                        }
                    }
                }

                // Next button
                AnimatedVisibility(visible = selected != null, enter = scaleIn() + fadeIn()) {
                    Button(
                        onClick = {
                            qNum++
                            question = MathQuestion.random()
                            selected = null
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(containerColor = PawGreen),
                        modifier = Modifier.height(56.dp).padding(horizontal = 8.dp)
                    ) {
                        Text("Next! 🐾 ›", fontSize = 22.sp, fontWeight = FontWeight.Black)
                    }
                }

                Spacer(Modifier.weight(1f))
            }
        }

        if (showCelebration) {
            CelebrationOverlay(celebChar, celebChar.encouragements.random()) { showCelebration = false }
        }
    }
}

enum class AnswerState { Idle, Correct, Wrong }

@Composable
fun NumberBadge(number: Int, color: Color) {
    Box(
        modifier = Modifier.size(72.dp).background(color, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text("$number", fontSize = 42.sp, fontWeight = FontWeight.Black, color = Color.White)
    }
}

@Composable
fun AnswerTile(
    number: Int,
    state: AnswerState,
    modifier: Modifier = Modifier,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val bgColor = when (state) {
        AnswerState.Idle    -> Color.White
        AnswerState.Correct -> PawGreen
        AnswerState.Wrong   -> PawRed
    }
    val fgColor = if (state == AnswerState.Idle) PawBlue else Color.White

    Surface(
        onClick = onClick,
        modifier = modifier,
        enabled = enabled,
        shape = RoundedCornerShape(20.dp),
        color = bgColor,
        shadowElevation = 6.dp
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("$number", fontSize = 52.sp, fontWeight = FontWeight.Black, color = fgColor)
            when (state) {
                AnswerState.Correct -> Text("✅ Correct!", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                AnswerState.Wrong   -> Text("❌ Try again!", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                AnswerState.Idle    -> {}
            }
        }
    }
}
