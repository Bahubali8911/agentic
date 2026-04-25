import SwiftUI

struct CharacterBubble: View {
    let character: PawCharacter
    let message: String

    @State private var bounce = false

    var body: some View {
        HStack(alignment: .top, spacing: 14) {
            ZStack {
                Circle()
                    .fill(character.color)
                    .frame(width: 72, height: 72)
                    .shadow(color: character.color.opacity(0.5), radius: 6, x: 0, y: 3)
                Text(character.emoji)
                    .font(.system(size: 40))
            }
            .offset(y: bounce ? -6 : 0)
            .animation(
                .easeInOut(duration: 0.8).repeatForever(autoreverses: true),
                value: bounce
            )

            VStack(alignment: .leading, spacing: 4) {
                Text(character.name)
                    .font(.system(size: 13, weight: .bold, design: .rounded))
                    .foregroundColor(character.color)
                Text(message)
                    .font(.system(size: 17, weight: .semibold, design: .rounded))
                    .foregroundColor(.white)
                    .fixedSize(horizontal: false, vertical: true)
            }
            .padding(.horizontal, 16)
            .padding(.vertical, 12)
            .background(
                RoundedRectangle(cornerRadius: 18)
                    .fill(.white.opacity(0.18))
                    .overlay(
                        RoundedRectangle(cornerRadius: 18)
                            .strokeBorder(character.color.opacity(0.55), lineWidth: 2)
                    )
            )

            Spacer(minLength: 0)
        }
        .onAppear { bounce = true }
    }
}
