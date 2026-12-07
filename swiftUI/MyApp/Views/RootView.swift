import SwiftUI

// Article 4, sections 5 and 6.2: two tabs, each with its own stack, and deep link myapp://profiles/42
struct RootView: View {
    enum AppTab: Hashable { case profiles, settings }

    @State private var selection: AppTab = .profiles
    @State private var profilesPath: [Route] = []   // one path per tab
    private let service: ProfileService = InMemoryProfileService()

    var body: some View {
        TabView(selection: $selection) {
            Tab("Profiles", systemImage: "person.2", value: AppTab.profiles) {
                ProfilesFlow(path: $profilesPath, service: service)
            }
            Tab("Settings", systemImage: "gearshape", value: AppTab.settings) {
                NavigationStack { SettingsScreen() }
            }
        }
        .onOpenURL { url in
            guard url.host == "profiles",
                  let id = url.pathComponents.dropFirst().first else { return }
            selection = .profiles
            profilesPath = [.profile(id: id)]
        }
    }
}

#Preview {
    RootView()
}
