import SwiftUI

struct MathView: View {
    @State private var question = MathQuestion.random()
    @State private var selected: Int? = nil
    @State private var showCelebration = false
    @State private var shakeWrong = false
    @State private var celebChar = PawCharacter.all.randomElement()!
    @State private var score = 0
    @State private var questionCount = 0

    var body: some View {
        ZStack {
            AppTheme.backgroundGradient
                .ignoresSafeArea()

            VStack(spacing: 20) {
                // Score bar
                HStack {
                    Label("\(score)", systemImage: "star.fill")
                        .font(.system(size: 20, weight: .black, design: .rounded))
                        .foregroundColor(.white)
                        .padding(.horizontal, 18)
                        .padding(.vertical, 9)
                        .background(Capsule().fill(.white.opacity(0.2)))

                    Spacer()

                    Text("Q\(questionCount + 1)")
                        .font(.system(size: 18, weight: .bold, design: .rounded))
                        .foregroundColor(.white.opacity(0.8))
                        .padding(.horizontal, 16)
                        .padding(.vertical, 9)
                        .background(Capsule().fill(.white.opacity(0.15)))
                }
                .padding(.horizontal, 24)

                // Question card
                VStack(spacing: 14) {
                    Text("What is")
                        .font(.system(size: 22, weight: .bold, design: .rounded))
                        .foregroundColor(.white.opacity(0.9))

                    HStack(spacing: 10) {
                        NumberBadge(number: question.num1, color: AppTheme.pawBlue)
                        Text("+")
                            .font(.system(size: 52, weight: .black, design: .rounded))
                            .foregroundColor(.white)
                        NumberBadge(number: question.num2, color: AppTheme.pawRed)
                        Text("=")
                            .font(.system(size: 52, weight: .black, design: .rounded))
                            .foregroundColor(.white)
                        Text("?")
                            .font(.system(size: 60, weight: .black, design: .rounded))
                            .foregroundColor(AppTheme.pawYellow)
                    }

                    // Visual paw/star hints
                    HStack(spacing: 20) {
                        VStack(spacing: 4) {
                            HStack(spacing: 3) {
                                ForEach(0..<question.num1, id: \.self) { _ in
                                    Text("🐾").font(.title3)
                                }
                            }
                            Text("\(question.num1)")
                                .font(.system(size: 13, weight: .bold, design: .rounded))
                                .foregroundColor(.white.opacity(0.7))
                        }

                        Text("+")
                            .font(.title2.bold())
                            .foregroundColor(.white.opacity(0.8))

                        VStack(spacing: 4) {
                            HStack(spacing: 3) {
                                ForEach(0..<question.num2, id: \.self) { _ in
                                    Text("⭐").font(.title3)
                                }
                            }
                            Text("\(question.num2)")
                                .font(.system(size: 13, weight: .bold, design: .rounded))
                                .foregroundColor(.white.opacity(0.7))
                        }
                    }
                }
                .padding(20)
                .background(RoundedRectangle(cornerRadius: 26).fill(.white.opacity(0.15)))
                .padding(.horizontal, 24)
                .offset(x: shakeWrong ? 10 : 0)
                .animation(
                    shakeWrong
                        ? .easeInOut(duration: 0.07).repeatCount(5, autoreverses: true)
                        : .default,
                    value: shakeWrong
                )

                // 2×2 answer grid
                LazyVGrid(
                    columns: [GridItem(.flexible()), GridItem(.flexible())],
                    spacing: 16
                ) {
                    ForEach(question.allAnswers, id: \.self) { answer in
                        AnswerButton(
                            number: answer,
                            state: buttonState(for: answer),
                            action: { checkAnswer(answer) }
                        )
                    }
                }
                .padding(.horizontal, 24)
                .disabled(selected != nil)
                .animation(.spring(response: 0.35), value: selected)

                // Next button appears after answering
                if selected != nil {
                    Button(action: nextQuestion) {
                        HStack(spacing: 8) {
                            Text("Next! 🐾")
                                .font(.system(size: 22, weight: .black, design: .rounded))
                            Image(systemName: "arrow.right.circle.fill")
                                .font(.title2)
                        }
                        .foregroundColor(.white)
                        .padding(.horizontal, 44)
                        .padding(.vertical, 16)
                        .background(
                            Capsule()
                                .fill(AppTheme.pawGreen)
                                .shadow(color: AppTheme.pawGreen.opacity(0.55), radius: 12, x: 0, y: 4)
                        )
                    }
                    .transition(.scale.combined(with: .opacity))
                }

                Spacer()
            }
            .padding(.top, 8)

            if showCelebration {
                CelebrationOverlay(
                    character: celebChar,
                    message: celebChar.encouragements.randomElement()!,
                    isShowing: $showCelebration
                )
            }
        }
        .navigationTitle("Math")
        .navigationBarTitleDisplayMode(.inline)
        .animation(.spring(response: 0.4, dampingFraction: 0.75), value: selected)
    }

    private func buttonState(for answer: Int) -> AnswerButton.AnswerState {
        guard let sel = selected else { return .idle }
        if answer == question.answer { return .correct }
        if answer == sel { return .wrong }
        return .idle
    }

    private func checkAnswer(_ answer: Int) {
        guard selected == nil else { return }
        selected = answer
        if answer == question.answer {
            score += 1
            celebChar = PawCharacter.all.randomElement()!
            withAnimation { showCelebration = true }
            DispatchQueue.main.asyncAfter(deadline: .now() + 2.4) {
                withAnimation { showCelebration = false }
            }
        } else {
            shakeWrong = true
            DispatchQueue.main.asyncAfter(deadline: .now() + 0.45) {
                shakeWrong = false
            }
        }
    }

    private func nextQuestion() {
        questionCount += 1
        withAnimation(.easeOut(duration: 0.18)) { selected = nil }
        DispatchQueue.main.asyncAfter(deadline: .now() + 0.2) {
            withAnimation { question = MathQuestion.random() }
        }
    }
}

// MARK: - Supporting Views

struct NumberBadge: View {
    let number: Int
    let color: Color

    var body: some View {
        ZStack {
            Circle()
                .fill(color)
                .frame(width: 72, height: 72)
                .shadow(color: color.opacity(0.5), radius: 6, x: 0, y: 3)
            Text("\(number)")
                .font(.system(size: 42, weight: .black, design: .rounded))
                .foregroundColor(.white)
        }
    }
}

struct AnswerButton: View {
    enum AnswerState { case idle, correct, wrong }

    let number: Int
    let state: AnswerState
    let action: () -> Void

    @State private var isPressed = false

    private var bgColor: Color {
        switch state {
        case .idle:    return .white
        case .correct: return AppTheme.pawGreen
        case .wrong:   return AppTheme.pawRed
        }
    }

    private var fgColor: Color { state == .idle ? AppTheme.pawBlue : .white }

    var body: some View {
        Button(action: action) {
            ZStack {
                RoundedRectangle(cornerRadius: 20)
                    .fill(bgColor)
                    .shadow(color: bgColor.opacity(0.45), radius: 8, x: 0, y: 4)

                VStack(spacing: 6) {
                    Text("\(number)")
                        .font(.system(size: 52, weight: .black, design: .rounded))
                        .foregroundColor(fgColor)

                    switch state {
                    case .correct:
                        Text("✅ Correct!")
                            .font(.system(size: 14, weight: .bold, design: .rounded))
                            .foregroundColor(.white)
                    case .wrong:
                        Text("❌ Try again!")
                            .font(.system(size: 14, weight: .bold, design: .rounded))
                            .foregroundColor(.white)
                    case .idle:
                        EmptyView()
                    }
                }
                .padding(.vertical, 14)
            }
        }
        .scaleEffect(isPressed ? 0.92 : 1.0)
        .animation(.spring(response: 0.22, dampingFraction: 0.7), value: isPressed)
        .simultaneousGesture(
            DragGesture(minimumDistance: 0)
                .onChanged { _ in isPressed = true }
                .onEnded   { _ in isPressed = false }
        )
    }
}
