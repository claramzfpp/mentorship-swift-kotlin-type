import SwiftUI

// Article 4, section 3.1: the stack is data (`[Route]`) and belongs to the app.
// Difference from the article: `path` lives in RootView (as a binding) so a deep link
// can switch tabs and build the stack, as the article suggests in section 6.2.
enum Route: Hashable {
    case profile(id: String)
}

struct ProfilesFlow: View {
    @Binding var path: [Route]
    let service: ProfileService

    var body: some View {
        NavigationStack(path: $path) {
            ProfileListScreen(service: service)
                .navigationTitle("Profiles")
                .navigationDestination(for: Route.self) { route in
                    switch route {
                    case .profile(let id):
                        ProfileScreen(id: id, service: service)
                            .navigationTitle("Profile")
                    }
                }
        }
    }
}
