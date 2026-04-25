import SwiftUI

struct MenuButton: View {
    let title: String
    let subtitle: String
    let emoji: String
    let color: Color

    @State private var isPressed = false

    var body: some View {
        HStack(spacing: 16) {
            ZStack {
                Circle()
                    .fill(.white.opacity(0.25))
                    .frame(width: 74, height: 74)
                Text(emoji)
                    .font(.system(size: 42))
            }

            VStack(alignment: .leading, spacing: 4) {
                Text(title)
                    .font(.system(size: 30, weight: .black, design: .rounded))
                    .foregroundColor(.white)
                Text(subtitle)
                    .font(.system(size: 15, weight: .semibold, design: .rounded))
                    .foregroundColor(.white.opacity(0.88))
            }

            Spacer()

            Image(systemName: "chevron.right.circle.fill")
                .font(.system(size: 30))
                .foregroundColor(.white.opacity(0.7))
        }
        .padding(.horizontal, 20)
        .padding(.vertical, 18)
        .background(
            RoundedRectangle(cornerRadius: 24)
                .fill(color)
                .shadow(color: color.opacity(0.55), radius: 12, x: 0, y: 6)
        )
        .scaleEffect(isPressed ? 0.95 : 1.0)
        .animation(.spring(response: 0.25, dampingFraction: 0.7), value: isPressed)
        .simultaneousGesture(
            DragGesture(minimumDistance: 0)
                .onChanged { _ in isPressed = true }
                .onEnded   { _ in isPressed = false }
        )
    }
}
