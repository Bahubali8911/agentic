import SwiftUI

private struct StarParticle: Identifiable {
    let id = UUID()
    let x: CGFloat
    let y: CGFloat
    let size: CGFloat
    let emoji: String
    let rotation: Double
}

struct CelebrationOverlay: View {
    let character: PawCharacter
    let message: String
    @Binding var isShowing: Bool

    @State private var scale: CGFloat = 0.3
    @State private var stars: [StarParticle] = []
    @State private var starOpacity: Double = 0

    private let confettiPool = ["⭐", "🌟", "✨", "🎉", "🐾", "💫", "🎊"]

    var body: some View {
        ZStack {
            Color.black.opacity(0.50)
                .ignoresSafeArea()
                .onTapGesture { dismiss() }

            ForEach(stars) { star in
                Text(star.emoji)
                    .font(.system(size: star.size))
                    .offset(x: star.x, y: star.y)
                    .rotationEffect(.degrees(star.rotation))
                    .opacity(starOpacity)
            }

            VStack(spacing: 22) {
                ZStack {
                    Circle()
                        .fill(
                            RadialGradient(
                                colors: [character.color, character.color.opacity(0.55)],
                                center: .center, startRadius: 20, endRadius: 90
                            )
                        )
                        .frame(width: 170, height: 170)
                        .shadow(color: character.color.opacity(0.65), radius: 24, x: 0, y: 8)
                    Text(character.emoji)
                        .font(.system(size: 96))
                }

                Text("🌟 Amazing! 🌟")
                    .font(.system(size: 36, weight: .black, design: .rounded))
                    .foregroundColor(AppTheme.pawYellow)

                VStack(spacing: 6) {
                    Text(character.name + " says:")
                        .font(.system(size: 15, weight: .bold, design: .rounded))
                        .foregroundColor(character.color)
                    Text(message)
                        .font(.system(size: 20, weight: .bold, design: .rounded))
                        .foregroundColor(.white)
                        .multilineTextAlignment(.center)
                        .padding(.horizontal, 12)
                }
                .padding(20)
                .background(
                    RoundedRectangle(cornerRadius: 22)
                        .fill(.white.opacity(0.15))
                        .overlay(
                            RoundedRectangle(cornerRadius: 22)
                                .strokeBorder(character.color.opacity(0.7), lineWidth: 3)
                        )
                )

                Text("Tap anywhere to continue")
                    .font(.system(size: 14, weight: .medium, design: .rounded))
                    .foregroundColor(.white.opacity(0.55))
            }
            .padding(32)
            .scaleEffect(scale)
        }
        .onAppear {
            stars = makeStars()
            withAnimation(.spring(response: 0.5, dampingFraction: 0.58)) { scale = 1.0 }
            withAnimation(.easeIn(duration: 0.35)) { starOpacity = 1.0 }
        }
    }

    private func dismiss() {
        withAnimation(.easeOut(duration: 0.22)) {
            scale = 0.8
            isShowing = false
        }
    }

    private func makeStars() -> [StarParticle] {
        (0..<28).map { _ in
            StarParticle(
                x: CGFloat.random(in: -210...210),
                y: CGFloat.random(in: -400...400),
                size: CGFloat.random(in: 16...44),
                emoji: confettiPool.randomElement()!,
                rotation: Double.random(in: -50...50)
            )
        }
    }
}
