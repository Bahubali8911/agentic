import SwiftUI

struct LettersView: View {
    @State private var index = 0
    @State private var showWord = false
    @State private var showCelebration = false
    @State private var celebChar = PawCharacter.all.randomElement()!
    @State private var celebMessage = ""
    @State private var cardOffset: CGFloat = 0

    private let cardColors: [Color] = [
        AppTheme.pawBlue, AppTheme.pawRed, AppTheme.pawGreen,
        AppTheme.pawOrange, AppTheme.pawPink, AppTheme.pawPurple
    ]

    private var cardColor: Color { cardColors[index % cardColors.count] }

    var body: some View {
        ZStack {
            AppTheme.backgroundGradient
                .ignoresSafeArea()

            VStack(spacing: 20) {
                // Progress bar
                VStack(spacing: 6) {
                    HStack {
                        Text("Letter \(index + 1) of 26")
                            .font(.system(size: 16, weight: .semibold, design: .rounded))
                            .foregroundColor(.white.opacity(0.88))
                        Spacer()
                        Text(alphabet[index].letter)
                            .font(.system(size: 18, weight: .black, design: .rounded))
                            .foregroundColor(AppTheme.pawYellow)
                    }
                    GeometryReader { geo in
                        ZStack(alignment: .leading) {
                            Capsule().fill(.white.opacity(0.22)).frame(height: 10)
                            Capsule()
                                .fill(AppTheme.pawYellow)
                                .frame(
                                    width: geo.size.width * CGFloat(index + 1) / 26,
                                    height: 10
                                )
                                .animation(.spring(response: 0.4), value: index)
                        }
                    }
                    .frame(height: 10)
                }
                .padding(.horizontal, 24)

                // Tappable letter card
                Button {
                    withAnimation(.spring(response: 0.4, dampingFraction: 0.7)) {
                        showWord = true
                    }
                } label: {
                    ZStack {
                        RoundedRectangle(cornerRadius: 32)
                            .fill(.white)
                            .shadow(color: cardColor.opacity(0.35), radius: 16, x: 0, y: 8)

                        RoundedRectangle(cornerRadius: 32)
                            .strokeBorder(cardColor, lineWidth: 5)

                        VStack(spacing: 14) {
                            Text(alphabet[index].letter)
                                .font(.system(size: 130, weight: .black, design: .rounded))
                                .foregroundColor(cardColor)

                            if showWord {
                                VStack(spacing: 8) {
                                    Text(alphabet[index].emoji)
                                        .font(.system(size: 56))
                                    Text(alphabet[index].word)
                                        .font(.system(size: 30, weight: .black, design: .rounded))
                                        .foregroundColor(cardColor)
                                }
                                .transition(.scale.combined(with: .opacity))
                            } else {
                                Text("Tap to see!")
                                    .font(.system(size: 20, weight: .semibold, design: .rounded))
                                    .foregroundColor(.gray.opacity(0.65))
                            }
                        }
                        .padding(24)
                    }
                }
                .buttonStyle(.plain)
                .frame(maxHeight: 360)
                .padding(.horizontal, 24)
                .offset(x: cardOffset)
                .gesture(
                    DragGesture()
                        .onEnded { value in
                            if value.translation.width < -60, index < 25 {
                                slideCard(direction: -1) { index += 1 }
                                if showWord { celebrate() }
                            } else if value.translation.width > 60, index > 0 {
                                slideCard(direction: 1) { index -= 1 }
                            }
                        }
                )

                // Arrow navigation
                HStack(spacing: 28) {
                    Button {
                        guard index > 0 else { return }
                        slideCard(direction: 1) { index -= 1 }
                    } label: {
                        Image(systemName: "arrow.left.circle.fill")
                            .font(.system(size: 62))
                            .foregroundColor(index > 0 ? .white : .white.opacity(0.22))
                    }
                    .disabled(index <= 0)

                    VStack(spacing: 4) {
                        Text("🐾 🐾 🐾")
                            .font(.title2)
                        Text("Swipe or tap arrows")
                            .font(.system(size: 13, weight: .medium, design: .rounded))
                            .foregroundColor(.white.opacity(0.65))
                    }

                    Button {
                        guard index < 25 else { return }
                        slideCard(direction: -1) { index += 1 }
                        if showWord { celebrate() }
                    } label: {
                        Image(systemName: "arrow.right.circle.fill")
                            .font(.system(size: 62))
                            .foregroundColor(AppTheme.pawYellow)
                    }
                    .disabled(index >= 25)
                }
                .padding(.horizontal, 24)
            }
            .padding(.top, 8)

            if showCelebration {
                CelebrationOverlay(
                    character: celebChar,
                    message: celebMessage,
                    isShowing: $showCelebration
                )
            }
        }
        .navigationTitle("Letters A – Z")
        .navigationBarTitleDisplayMode(.inline)
    }

    private func slideCard(direction: CGFloat, change: @escaping () -> Void) {
        withAnimation(.easeIn(duration: 0.15)) {
            cardOffset = direction * -300
            showWord = false
        }
        DispatchQueue.main.asyncAfter(deadline: .now() + 0.15) {
            change()
            cardOffset = direction * 300
            withAnimation(.spring(response: 0.4, dampingFraction: 0.75)) {
                cardOffset = 0
            }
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
