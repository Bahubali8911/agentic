import SwiftUI

struct HomeView: View {
    @State private var animatePaws = false
    @State private var showGreeting = false
    @State private var character = PawCharacter.all.randomElement()!

    private let pawOffsets: [(CGFloat, CGFloat)] = [
        (-160, -300), (-80, 90), (140, -230),
        (155, 160), (-35, 310), (175, -60)
    ]

    var body: some View {
        NavigationStack {
            ZStack {
                AppTheme.backgroundGradient
                    .ignoresSafeArea()

                // Floating decorative paw prints
                ForEach(0..<pawOffsets.count, id: \.self) { i in
                    Image(systemName: "pawprint.fill")
                        .font(.system(size: 50))
                        .foregroundColor(.white)
                        .offset(x: pawOffsets[i].0, y: pawOffsets[i].1)
                        .opacity(animatePaws ? 0.22 : 0.06)
                        .rotationEffect(.degrees(animatePaws ? 12 : -12))
                        .scaleEffect(animatePaws ? 1.12 : 0.88)
                        .animation(
                            .easeInOut(duration: 2.6 + Double(i) * 0.35)
                                .repeatForever(autoreverses: true)
                                .delay(Double(i) * 0.28),
                            value: animatePaws
                        )
                }

                ScrollView {
                    VStack(spacing: 28) {
                        // Title
                        VStack(spacing: 6) {
                            HStack(spacing: 10) {
                                Image(systemName: "pawprint.fill")
                                    .foregroundColor(AppTheme.pawYellow)
                                    .font(.system(size: 34))
                                Text("PAW PATROL")
                                    .font(.system(size: 38, weight: .black, design: .rounded))
                                    .foregroundColor(.white)
                                Image(systemName: "pawprint.fill")
                                    .foregroundColor(AppTheme.pawYellow)
                                    .font(.system(size: 34))
                            }
                            Text("Learning Academy")
                                .font(.system(size: 22, weight: .bold, design: .rounded))
                                .foregroundColor(AppTheme.pawYellow)
                        }
                        .shadow(color: .black.opacity(0.22), radius: 4, x: 0, y: 2)
                        .padding(.top, 20)

                        // Character greeting bubble
                        if showGreeting {
                            CharacterBubble(
                                character: character,
                                message: "Hi! Ready to learn? Let's go! 🐾"
                            )
                            .padding(.horizontal, 24)
                            .transition(
                                .asymmetric(
                                    insertion: .scale(scale: 0.65).combined(with: .opacity),
                                    removal: .opacity
                                )
                            )
                        }

                        // Learning module buttons
                        VStack(spacing: 18) {
                            NavigationLink(destination: NumbersView()) {
                                MenuButton(
                                    title: "Numbers",
                                    subtitle: "Count 1 to 10! 🐾🐾🐾",
                                    emoji: "🔢",
                                    color: AppTheme.pawBlue
                                )
                            }
                            .buttonStyle(.plain)

                            NavigationLink(destination: LettersView()) {
                                MenuButton(
                                    title: "Letters",
                                    subtitle: "Learn A to Z!",
                                    emoji: "🔤",
                                    color: AppTheme.pawRed
                                )
                            }
                            .buttonStyle(.plain)

                            NavigationLink(destination: MathView()) {
                                MenuButton(
                                    title: "Math",
                                    subtitle: "Add numbers together!",
                                    emoji: "⭐",
                                    color: AppTheme.pawGreen
                                )
                            }
                            .buttonStyle(.plain)
                        }
                        .padding(.horizontal, 24)

                        // Footer paw prints
                        HStack(spacing: 10) {
                            ForEach(0..<5, id: \.self) { i in
                                Image(systemName: "pawprint.fill")
                                    .foregroundColor(.white.opacity(0.65))
                                    .font(.title2)
                                    .rotationEffect(.degrees(Double(i) * 15 - 30))
                            }
                        }
                        .padding(.bottom, 24)
                    }
                }
            }
            .navigationBarHidden(true)
        }
        .onAppear {
            animatePaws = true
            withAnimation(.spring(response: 0.7, dampingFraction: 0.75).delay(0.55)) {
                showGreeting = true
            }
        }
    }
}
