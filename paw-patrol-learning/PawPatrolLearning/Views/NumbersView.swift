import SwiftUI

struct NumbersView: View {
    @State private var current = 1
    @State private var numberScale: CGFloat = 1.0
    @State private var showCelebration = false
    @State private var celebChar = PawCharacter.all.randomElement()!
    @State private var celebMessage = ""

    private let words = [
        "", "One", "Two", "Three", "Four", "Five",
        "Six", "Seven", "Eight", "Nine", "Ten"
    ]

    var body: some View {
        ZStack {
            AppTheme.backgroundGradient
                .ignoresSafeArea()

            VStack(spacing: 24) {
                // Big animated number circle
                ZStack {
                    Circle()
                        .fill(.white)
                        .frame(width: 190, height: 190)
                        .shadow(
                            color: AppTheme.numberColors[current].opacity(0.45),
                            radius: 18, x: 0, y: 6
                        )
                    Circle()
                        .strokeBorder(AppTheme.numberColors[current], lineWidth: 7)
                        .frame(width: 190, height: 190)
                    Text("\(current)")
                        .font(.system(size: 115, weight: .black, design: .rounded))
                        .foregroundColor(AppTheme.numberColors[current])
                }
                .scaleEffect(numberScale)
                .animation(.spring(response: 0.4, dampingFraction: 0.55), value: current)

                Text(words[current])
                    .font(.system(size: 44, weight: .black, design: .rounded))
                    .foregroundColor(.white)
                    .shadow(color: .black.opacity(0.2), radius: 2)
                    .contentTransition(.numericText())
                    .animation(.spring, value: current)

                // Paw print counter
                VStack(spacing: 10) {
                    Text("Count the paw prints! 🐾")
                        .font(.system(size: 18, weight: .semibold, design: .rounded))
                        .foregroundColor(.white.opacity(0.9))

                    LazyVGrid(
                        columns: Array(repeating: GridItem(.fixed(52), spacing: 6), count: 5),
                        spacing: 6
                    ) {
                        ForEach(0..<current, id: \.self) { i in
                            Image(systemName: "pawprint.fill")
                                .font(.system(size: 38))
                                .foregroundColor(AppTheme.numberColors[current])
                                .transition(.scale.combined(with: .opacity))
                                .id("\(current)-\(i)")
                        }
                    }
                    .animation(.spring(response: 0.35, dampingFraction: 0.65), value: current)
                }
                .padding(20)
                .background(
                    RoundedRectangle(cornerRadius: 22)
                        .fill(.white.opacity(0.15))
                )
                .padding(.horizontal, 24)

                // Prev / Next navigation
                HStack(spacing: 50) {
                    Button {
                        guard current > 1 else { return }
                        bump { current -= 1 }
                    } label: {
                        Image(systemName: "arrow.left.circle.fill")
                            .font(.system(size: 68))
                            .foregroundColor(current > 1 ? .white : .white.opacity(0.22))
                    }
                    .disabled(current <= 1)

                    Button {
                        guard current < 10 else { return }
                        bump { current += 1 }
                        celebrate()
                    } label: {
                        Image(systemName: "arrow.right.circle.fill")
                            .font(.system(size: 68))
                            .foregroundColor(AppTheme.pawYellow)
                    }
                    .disabled(current >= 10)
                }
            }
            .padding(.top, 10)

            if showCelebration {
                CelebrationOverlay(
                    character: celebChar,
                    message: celebMessage,
                    isShowing: $showCelebration
                )
            }
        }
        .navigationTitle("Numbers 1 – 10")
        .navigationBarTitleDisplayMode(.inline)
    }

    private func bump(_ change: () -> Void) {
        withAnimation(.easeIn(duration: 0.08)) { numberScale = 0.82 }
        DispatchQueue.main.asyncAfter(deadline: .now() + 0.08) {
            change()
            withAnimation(.spring(response: 0.38, dampingFraction: 0.52)) { numberScale = 1.0 }
        }
    }

    private func celebrate() {
        celebChar = PawCharacter.all.randomElement()!
        celebMessage = celebChar.encouragements.randomElement()!
        withAnimation { showCelebration = true }
        DispatchQueue.main.asyncAfter(deadline: .now() + 2.4) {
            withAnimation { showCelebration = false }
        }
    }
}
