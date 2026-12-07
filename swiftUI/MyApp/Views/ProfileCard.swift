import SwiftUI

// Article 2, section 7.2
struct ProfileCard: View {
    let profile: Profile

    var body: some View {
        HStack(spacing: 16) {
            AsyncImage(url: profile.avatarURL) { image in
                image.resizable().scaledToFill()
            } placeholder: {
                Color.gray.opacity(0.2)
            }
            .frame(width: 72, height: 72)
            .clipShape(Circle())

            VStack(alignment: .leading, spacing: 4) {
                Badge(label: profile.tag, color: .green)
                Text(profile.name)
                    .font(.system(size: 18, weight: .heavy))
                Text(profile.role)
                    .font(.system(size: 14))
                    .foregroundStyle(.secondary)
            }
        }
        .frame(maxWidth: .infinity, alignment: .leading)
        .padding(16)
        .background(.background, in: RoundedRectangle(cornerRadius: 20))
        .shadow(color: .black.opacity(0.1), radius: 4, y: 2)
    }
}

#Preview {
    ProfileCard(profile: Profile(
        id: "1", name: "Marina Costa", role: "Software engineer", tag: "Mentor", avatarURL: nil
    ))
    .padding()
}
