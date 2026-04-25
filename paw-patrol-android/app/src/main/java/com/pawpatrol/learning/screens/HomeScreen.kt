package com.pawpatrol.learning.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.pawpatrol.learning.model.PawCharacter
import com.pawpatrol.learning.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(nav: NavController) {
    val character = remember { PawCharacter.all.random() }
    var showGreeting by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "paws")
    val pawAlpha by infiniteTransition.animateFloat(
        initialValue = 0.08f, targetValue = 0.25f,
        animationSpec = infiniteRepeatable(tween(2600), RepeatMode.Reverse),
        label = "alpha"
    )

    LaunchedEffect(Unit) {
        delay(600)
        showGreeting = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(listOf(SkyTop, SkyBottom)))
    ) {
        // Decorative paw prints
        listOf(
            Pair(-160f, -300f), Pair(-80f, 90f), Pair(140f, -230f),
            Pair(155f, 160f),  Pair(-35f, 310f), Pair(175f, -60f)
        ).forEachIndexed { i, (x, y) ->
            Text(
                "🐾", fontSize = 48.sp,
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(x.dp, y.dp)
                    .alpha(pawAlpha)
                    .rotate((i * 30 - 75).toFloat())
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            // Title
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("🐾", fontSize = 32.sp)
                    Text(
                        "PAW PATROL",
                        fontSize = 36.sp, fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                    Text("🐾", fontSize = 32.sp)
                }
                Text(
                    "Learning Academy",
                    fontSize = 20.sp, fontWeight = FontWeight.Bold,
                    color = PawYellow
                )
            }

            // Greeting bubble
            AnimatedVisibility(
                visible = showGreeting,
                enter = scaleIn(spring(dampingRatio = 0.6f)) + fadeIn()
            ) {
                CharacterBubble(
                    character = character,
                    message = "Hi! Ready to learn? Let's go! 🐾"
                )
            }

            // Menu buttons
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                MenuCard("Numbers", "Count 1 to 10! 🐾🐾🐾", "🔢", PawBlue)   { nav.navigate("numbers") }
                MenuCard("Letters", "Learn A to Z!",          "🔤", PawRed)    { nav.navigate("letters") }
                MenuCard("Math",    "Add numbers together!",  "⭐", PawGreen)  { nav.navigate("math") }
            }

            // Footer
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                repeat(5) { i ->
                    Text("🐾", fontSize = 22.sp, modifier = Modifier.rotate((i * 15 - 30).toFloat()))
                }
            }
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
fun CharacterBubble(character: PawCharacter, message: String) {
    val infiniteTransition = rememberInfiniteTransition(label = "bounce")
    val offsetY by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = -8f,
        animationSpec = infiniteRepeatable(tween(800, easing = EaseInOut), RepeatMode.Reverse),
        label = "bounce"
    )

    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(72.dp)
                .offset(y = offsetY.dp)
                .background(character.color, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text(character.emoji, fontSize = 36.sp)
        }

        Surface(
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(18.dp),
            color = Color.White.copy(alpha = 0.18f),
            border = BorderStroke(2.dp, character.color.copy(alpha = 0.55f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(character.name, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = character.color)
                Text(message, fontSize = 16.sp, fontWeight = FontWeight.SemiBold, color = Color.White)
            }
        }
    }
}

@Composable
fun MenuCard(title: String, subtitle: String, emoji: String, color: Color, onClick: () -> Unit) {
    var pressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (pressed) 0.95f else 1f, label = "press")

    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().scale(scale),
        shape = RoundedCornerShape(24.dp),
        color = color,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(Color.White.copy(alpha = 0.22f), CircleShape),
                contentAlignment = Alignment.Center
            ) { Text(emoji, fontSize = 38.sp) }

            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 28.sp, fontWeight = FontWeight.Black, color = Color.White)
                Text(subtitle, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = Color.White.copy(alpha = 0.88f))
            }

            Text("›", fontSize = 30.sp, color = Color.White.copy(alpha = 0.7f))
        }
    }
}
