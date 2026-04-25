# 🐾 PAW Patrol Learning Academy

A PAW Patrol-themed iOS learning app for young kids (ages 3–5). Covers **Numbers**, **Letters**, and **Math** with character celebrations and encouragement.

Built with **SwiftUI** — works on both **iPhone and iPad**.

---

## Features

| Module   | What your child learns                                  |
|----------|---------------------------------------------------------|
| Numbers  | Count 1–10 with paw print visuals and animated numbers  |
| Letters  | Alphabet A–Z with PAW Patrol themed words (swipeable)   |
| Math     | Simple addition (1+5=?) with 4-choice answer buttons    |

- **PAW Patrol characters** (Chase, Marshall, Skye, Rubble, Rocky, Zuma) pop up with random encouraging messages every time your child gets something right
- **Celebration overlay** with confetti, character speech bubble, and "🌟 Amazing! 🌟"
- **Big, tap-friendly buttons** designed for small fingers
- **Visual hints** — paw prints and stars show the numbers being added
- **Shake animation** on wrong answers (gentle, not punishing)
- **Score tracker** in Math mode

---

## Getting Started (Xcode Setup)

### Requirements
- macOS 13+
- Xcode 15+
- iOS 17+ deployment target (iPhone & iPad)

### Steps

1. **Open Xcode** → File → New → Project
2. Choose **App** (under iOS), click Next
3. Set:
   - **Product Name:** `PawPatrolLearning`
   - **Interface:** SwiftUI
   - **Language:** Swift
   - Uncheck "Include Tests" (optional)
4. Save the project somewhere on your Mac
5. **Delete** the auto-generated `ContentView.swift`
6. In Finder, drag the entire `PawPatrolLearning/` folder from this repo into your Xcode project navigator
   - Make sure "Copy items if needed" is checked
   - Add to target: PawPatrolLearning ✓
7. In Xcode, select your project → General → set **Minimum Deployments** to iOS 17.0
8. Under **Supported Destinations**, add both **iPhone** and **iPad**
9. Press **▶ Run** (or Cmd+R)

That's it — no third-party dependencies, no CocoaPods, no Swift Package Manager required.

---

## File Structure

```
PawPatrolLearning/
├── PawPatrolLearningApp.swift      ← App entry point
├── Theme/
│   └── AppTheme.swift              ← Colors & gradients
├── Models/
│   └── Models.swift                ← Characters, Letters, MathQuestion
└── Views/
    ├── HomeView.swift              ← Main menu
    ├── NumbersView.swift           ← Count 1–10
    ├── LettersView.swift           ← Alphabet A–Z (swipeable cards)
    ├── MathView.swift              ← Addition quiz
    ├── CelebrationOverlay.swift    ← Character celebration popup
    └── Components/
        ├── CharacterBubble.swift   ← Bouncing character speech bubble
        └── MenuButton.swift        ← Reusable menu button
```

---

## Customising

**Add more characters** — edit `Models.swift`, add a new `PawCharacter` to the `all` array.

**Change letter words** — edit the `alphabet` array in `Models.swift`.

**Harder math** — in `MathView.swift`, change `Int.random(in: 1...5)` to a larger range, e.g. `1...10`.

**Add subtraction** — extend `MathQuestion` with an operation type and update `MathView` to display "−".

---

## Screenshots

> Run the app in Xcode Simulator (iPad Pro 12.9" or iPhone 15) to preview all screens.

---

Made with ❤️ for little PAW Patrol fans everywhere. 🐾
