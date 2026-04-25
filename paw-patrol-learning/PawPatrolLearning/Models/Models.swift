import Foundation
import SwiftUI

// MARK: - PAW Patrol Characters

struct PawCharacter {
    let name: String
    let emoji: String
    let color: Color
    let encouragements: [String]

    static let chase = PawCharacter(
        name: "Chase",
        emoji: "🐶",
        color: AppTheme.pawBlue,
        encouragements: [
            "Chase is on the case! Great job! 🐾",
            "Ruff ruff! You got it right!",
            "No job too big, no pup too small — you're SUPER! 🌟",
            "Police pup Chase says: You're AMAZING!"
        ]
    )

    static let marshall = PawCharacter(
        name: "Marshall",
        emoji: "🚒",
        color: AppTheme.pawRed,
        encouragements: [
            "I'm fired up! You did great! 🔥",
            "Marshall is SO proud of you! ⭐",
            "Dalmatian power! You're on fire!",
            "Marshall says: Awesome job! 🌟"
        ]
    )

    static let skye = PawCharacter(
        name: "Skye",
        emoji: "🚁",
        color: AppTheme.pawPink,
        encouragements: [
            "This pup's gotta fly — great answer! ✈️",
            "Skye says you're sky-high AMAZING! 🌈",
            "Way to soar, superstar! 🌟",
            "Skye loves your answer! Keep it up! 🎀"
        ]
    )

    static let rubble = PawCharacter(
        name: "Rubble",
        emoji: "🏗️",
        color: AppTheme.pawYellow,
        encouragements: [
            "Rubble on the double! You rock! 💪",
            "Let's dig it — great job! ⭐",
            "Rubble says: AMAZING work!",
            "You built something great today! 🏆"
        ]
    )

    static let rocky = PawCharacter(
        name: "Rocky",
        emoji: "♻️",
        color: AppTheme.pawGreen,
        encouragements: [
            "Green means go — you're doing GREAT! 🌿",
            "Rocky says: Don't lose it — and you're a winner!",
            "Rocky is SO proud of you! ⭐",
            "You recycled that knowledge perfectly! 🌱"
        ]
    )

    static let zuma = PawCharacter(
        name: "Zuma",
        emoji: "🌊",
        color: AppTheme.pawOrange,
        encouragements: [
            "Let's dive in — you're doing GREAT! 🌊",
            "Zuma says: Making waves! 🎉",
            "Surf's up, superstar! You nailed it! ⭐",
            "Zuma is cheering for you! 🐾"
        ]
    )

    static let all: [PawCharacter] = [.chase, .marshall, .skye, .rubble, .rocky, .zuma]
}

// MARK: - Alphabet

struct Letter: Identifiable {
    let id = UUID()
    let letter: String
    let word: String
    let emoji: String
}

let alphabet: [Letter] = [
    Letter(letter: "A", word: "Adventure",  emoji: "🌟"),
    Letter(letter: "B", word: "Badge",       emoji: "🔵"),
    Letter(letter: "C", word: "Chase",       emoji: "🐶"),
    Letter(letter: "D", word: "Dog",         emoji: "🐕"),
    Letter(letter: "E", word: "Everest",     emoji: "❄️"),
    Letter(letter: "F", word: "Fire Truck",  emoji: "🚒"),
    Letter(letter: "G", word: "Good Job",    emoji: "👍"),
    Letter(letter: "H", word: "Helicopter",  emoji: "🚁"),
    Letter(letter: "I", word: "Incredible",  emoji: "🌈"),
    Letter(letter: "J", word: "Jump",        emoji: "⬆️"),
    Letter(letter: "K", word: "Kind",        emoji: "💝"),
    Letter(letter: "L", word: "Lookout",     emoji: "🏰"),
    Letter(letter: "M", word: "Marshall",    emoji: "🚒"),
    Letter(letter: "N", word: "Nice Work",   emoji: "🤝"),
    Letter(letter: "O", word: "Ocean",       emoji: "🌊"),
    Letter(letter: "P", word: "Paw Patrol",  emoji: "🐾"),
    Letter(letter: "Q", word: "Quick",       emoji: "⚡"),
    Letter(letter: "R", word: "Rubble",      emoji: "🏗️"),
    Letter(letter: "S", word: "Skye",        emoji: "✈️"),
    Letter(letter: "T", word: "Team",        emoji: "🏆"),
    Letter(letter: "U", word: "United",      emoji: "🤜"),
    Letter(letter: "V", word: "Valiant",     emoji: "💪"),
    Letter(letter: "W", word: "Woof",        emoji: "🐕"),
    Letter(letter: "X", word: "eXcellent",   emoji: "✨"),
    Letter(letter: "Y", word: "Yes!",        emoji: "🙌"),
    Letter(letter: "Z", word: "Zuma",        emoji: "🌊"),
]

// MARK: - Math

struct MathQuestion: Identifiable {
    let id = UUID()
    let num1: Int
    let num2: Int

    var answer: Int { num1 + num2 }

    var allAnswers: [Int] {
        var options = Set<Int>()
        options.insert(answer)
        for d in [1, -1, 2, -2, 3, -3].shuffled() {
            let c = answer + d
            if c >= 0 && c <= 15 { options.insert(c) }
            if options.count >= 4 { break }
        }
        var pad = 4
        while options.count < 4 {
            if answer + pad <= 15 { options.insert(answer + pad) }
            if options.count < 4 && answer - pad >= 0 { options.insert(answer - pad) }
            pad += 1
        }
        return Array(options).shuffled()
    }

    static func random() -> MathQuestion {
        MathQuestion(num1: Int.random(in: 1...5), num2: Int.random(in: 1...5))
    }
}
