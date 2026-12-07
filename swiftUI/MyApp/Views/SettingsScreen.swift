import SwiftUI

// "Settings" tab (article 4) + showcase of the small examples from articles 1 and 2
struct SettingsScreen: View {
    var body: some View {
        ScrollView {
            Screen {
                VStack(alignment: .leading, spacing: 24) {
                    section("Greeting (article 2, section 1)") { Greeting() }
                    section("Counter with @State (article 1, section 2)") { CounterView() }
                    section("Badge with props (article 2, section 3)") {
                        HStack {
                            Badge(label: "new", color: .green)
                            Badge(label: "error", color: .red)
                        }
                    }
                    section("Modifier order (article 2, section 5.3)") {
                        HStack(spacing: 24) {
                            Text("A").padding(16).background(.blue)   // background covers text + padding
                            Text("A").background(.blue).padding(16)   // background covers only the text
                        }
                    }
                    section("Label on the left, value on the right (article 2, section 6.3)") {
                        HStack {
                            Text("Name").frame(maxWidth: .infinity, alignment: .leading)
                            Text("Value")
                        }
                    }
                    section("Model and nullability (article 1, section 8)") {
                        let user = User(name: "Marina", nickname: nil)
                        Text(user.label)
                    }
                }
            }
        }
        .navigationTitle("Settings")
    }

    private func section<Content: View>(_ title: String, @ViewBuilder content: () -> Content) -> some View {
        VStack(alignment: .leading, spacing: 8) {
            Text(title).font(.caption).foregroundStyle(.secondary)
            content()
        }
    }
}

#Preview {
    NavigationStack { SettingsScreen() }
}
