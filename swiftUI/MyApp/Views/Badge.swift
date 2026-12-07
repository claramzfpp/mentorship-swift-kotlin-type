import SwiftUI

// Article 2, section 3
struct Badge: View {
    let label: String
    let color: Color

    var body: some View {
        Text(label)
            .font(.caption.bold())
            .foregroundStyle(.white)
            .padding(.horizontal, 10)
            .padding(.vertical, 4)
            .background(color, in: Capsule())
    }
}

#Preview {
    Badge(label: "new", color: .green)
}
