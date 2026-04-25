package com.pawpatrol.learning.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pawpatrol.learning.model.PawCharacter
import com.pawpatrol.learning.ui.theme.PawYellow
import kotlin.random.Random

private data class Particle(val x: Float, val y: Float, val size: Float, val emoji: String, val rot: Float)
private val confetti = listOf("⭐", "🌟", "✨", "🎉", "🐾", "💫", "🎊")

@Composable
fun CelebrationOverlay(character: PawCharacter, message: String, onDismiss: () -> Unit) {
    val particles = remember {
        (0..27).map {
            Particle(
                x = Random.nextFloat() * 400 - 200,
                y = Random.nextFloat() * 800 - 400,
                size = Random.nextFloat() * 24 + 16,
                emoji = confetti.random(),
                rot = Random.nextFloat() * 90 - 45
            )
        }
    }

    var scale by remember { mutableFloatStateOf(0.3f) }
    val animScale by animateFloatAsState(
        targetValue = scale,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = 300f),
        label = "scale"
    )

    LaunchedEffect(Unit) { scale = 1f }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.52f))
            .clickable { onDismiss() },
        contentAlignment = Alignment.Center
    ) {
        // Confetti
        particles.forEach { p ->
            Text(
                p.emoji, fontSize = p.size.sp,
                modifier = Modifier
                    .offset(p.x.dp, p.y.dp)
                    .align(Alignment.Center)
            )
        }

        // Main card
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
            modifier = Modifier
                .wrapContentSize()
                .padding(32.dp)
                .graphicsLayer(scaleX = animScale, scaleY = animScale)
        ) {
            // Character circle
            Box(
                modifier = Modifier
                    .size(170.dp)
                    .background(
                        Brush.radialGradient(listOf(character.color, character.color.copy(alpha = 0.5f))),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) { Text(character.emoji, fontSize = 96.sp) }

            Text("🌟 Amazing! 🌟", fontSize = 34.sp, fontWeight = FontWeight.Black, color = PawYellow)

            Surface(
                shape = RoundedCornerShape(22.dp),
                color = Color.White.copy(alpha = 0.15f),
                modifier = Modifier.border(3.dp, character.color.copy(alpha = 0.7f), RoundedCornerShape(22.dp))
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text("${character.name} says:", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = character.color)
                    Text(
                        message, fontSize = 20.sp, fontWeight = FontWeight.Bold,
                        color = Color.White, textAlign = TextAlign.Center
                    )
                }
            }

            Text("Tap anywhere to continue", fontSize = 14.sp, color = Color.White.copy(alpha = 0.55f))
        }
    }
}
