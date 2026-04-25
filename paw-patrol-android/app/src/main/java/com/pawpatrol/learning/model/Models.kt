package com.pawpatrol.learning.model

import androidx.compose.ui.graphics.Color
import com.pawpatrol.learning.ui.theme.*

data class PawCharacter(
    val name: String,
    val emoji: String,
    val color: Color,
    val encouragements: List<String>
) {
    companion object {
        val Chase = PawCharacter(
            name = "Chase", emoji = "🐶", color = PawBlue,
            encouragements = listOf(
                "Chase is on the case! Great job! 🐾",
                "Ruff ruff! You got it right!",
                "No job too big, no pup too small — you're SUPER! 🌟",
                "Police pup Chase says: You're AMAZING!"
            )
        )
        val Marshall = PawCharacter(
            name = "Marshall", emoji = "🚒", color = PawRed,
            encouragements = listOf(
                "I'm fired up! You did great! 🔥",
                "Marshall is SO proud of you! ⭐",
                "Dalmatian power! You're on fire!",
                "Marshall says: Awesome job! 🌟"
            )
        )
        val Skye = PawCharacter(
            name = "Skye", emoji = "🚁", color = PawPink,
            encouragements = listOf(
                "This pup's gotta fly — great answer! ✈️",
                "Skye says you're sky-high AMAZING! 🌈",
                "Way to soar, superstar! 🌟",
                "Skye loves your answer! Keep it up! 🎀"
            )
        )
        val Rubble = PawCharacter(
            name = "Rubble", emoji = "🏗️", color = PawYellow,
            encouragements = listOf(
                "Rubble on the double! You rock! 💪",
                "Let's dig it — great job! ⭐",
                "Rubble says: AMAZING work!",
                "You built something great today! 🏆"
            )
        )
        val Rocky = PawCharacter(
            name = "Rocky", emoji = "♻️", color = PawGreen,
            encouragements = listOf(
                "Green means go — you're doing GREAT! 🌿",
                "Rocky says: Don't lose it — you're a winner!",
                "Rocky is SO proud of you! ⭐",
                "You recycled that knowledge perfectly! 🌱"
            )
        )
        val Zuma = PawCharacter(
            name = "Zuma", emoji = "🌊", color = PawOrange,
            encouragements = listOf(
                "Let's dive in — you're doing GREAT! 🌊",
                "Zuma says: Making waves! 🎉",
                "Surf's up, superstar! You nailed it! ⭐",
                "Zuma is cheering for you! 🐾"
            )
        )
        val all = listOf(Chase, Marshall, Skye, Rubble, Rocky, Zuma)
    }
}

data class AlphabetEntry(
    val letter: String,
    val word: String,
    val emoji: String
)

val alphabet = listOf(
    AlphabetEntry("A", "Adventure",  "🌟"),
    AlphabetEntry("B", "Badge",       "🔵"),
    AlphabetEntry("C", "Chase",       "🐶"),
    AlphabetEntry("D", "Dog",         "🐕"),
    AlphabetEntry("E", "Everest",     "❄️"),
    AlphabetEntry("F", "Fire Truck",  "🚒"),
    AlphabetEntry("G", "Good Job",    "👍"),
    AlphabetEntry("H", "Helicopter",  "🚁"),
    AlphabetEntry("I", "Incredible",  "🌈"),
    AlphabetEntry("J", "Jump",        "⬆️"),
    AlphabetEntry("K", "Kind",        "💝"),
    AlphabetEntry("L", "Lookout",     "🏰"),
    AlphabetEntry("M", "Marshall",    "🚒"),
    AlphabetEntry("N", "Nice Work",   "🤝"),
    AlphabetEntry("O", "Ocean",       "🌊"),
    AlphabetEntry("P", "Paw Patrol",  "🐾"),
    AlphabetEntry("Q", "Quick",       "⚡"),
    AlphabetEntry("R", "Rubble",      "🏗️"),
    AlphabetEntry("S", "Skye",        "✈️"),
    AlphabetEntry("T", "Team",        "🏆"),
    AlphabetEntry("U", "United",      "🤜"),
    AlphabetEntry("V", "Valiant",     "💪"),
    AlphabetEntry("W", "Woof",        "🐕"),
    AlphabetEntry("X", "eXcellent",   "✨"),
    AlphabetEntry("Y", "Yes!",        "🙌"),
    AlphabetEntry("Z", "Zuma",        "🌊"),
)

data class MathQuestion(val num1: Int, val num2: Int) {
    val answer: Int get() = num1 + num2

    val allAnswers: List<Int> by lazy {
        val options = mutableSetOf(answer)
        for (d in listOf(1, -1, 2, -2, 3, -3).shuffled()) {
            val c = answer + d
            if (c >= 0 && c <= 15) options.add(c)
            if (options.size >= 4) break
        }
        var pad = 4
        while (options.size < 4) {
            if (answer + pad <= 15) options.add(answer + pad)
            if (options.size < 4 && answer - pad >= 0) options.add(answer - pad)
            pad++
        }
        options.toList().shuffled()
    }

    companion object {
        fun random() = MathQuestion((1..5).random(), (1..5).random())
    }
}
