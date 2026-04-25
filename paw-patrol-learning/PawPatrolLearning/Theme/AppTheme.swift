import SwiftUI

enum AppTheme {
    static let pawBlue   = Color(red: 0.18, green: 0.45, blue: 0.87)
    static let pawRed    = Color(red: 0.93, green: 0.24, blue: 0.24)
    static let pawYellow = Color(red: 1.00, green: 0.82, blue: 0.08)
    static let pawGreen  = Color(red: 0.20, green: 0.72, blue: 0.35)
    static let pawOrange = Color(red: 1.00, green: 0.52, blue: 0.08)
    static let pawPink   = Color(red: 0.96, green: 0.40, blue: 0.72)
    static let pawPurple = Color(red: 0.60, green: 0.30, blue: 0.88)

    static var backgroundGradient: LinearGradient {
        LinearGradient(
            colors: [
                Color(red: 0.28, green: 0.66, blue: 0.94),
                Color(red: 0.52, green: 0.86, blue: 1.00)
            ],
            startPoint: .top,
            endPoint: .bottom
        )
    }

    // Cycle through vibrant colors for numbers
    static let numberColors: [Color] = [
        .clear,
        pawRed, pawOrange, pawYellow, pawGreen, pawBlue,
        pawPink, pawPurple, pawOrange, pawRed, pawBlue
    ]
}
