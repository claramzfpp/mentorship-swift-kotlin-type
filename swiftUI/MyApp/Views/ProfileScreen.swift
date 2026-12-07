import SwiftUI

// Article 3, section 5.2 (profile detail, receives only the route's id)
struct ProfileScreen: View {
    let id: String
    @State private var viewModel: ProfileViewModel

    init(id: String, service: ProfileService) {
        self.id = id
        _viewModel = State(initialValue: ProfileViewModel(service: service))
    }

    var body: some View {
        Group {
            if viewModel.isLoading {
                ProgressView()
            } else if let message = viewModel.errorMessage {
                Text(message)
            } else if let profile = viewModel.profile {
                ProfileCard(profile: profile)
                    .padding(16)
            }
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .top)
        .task(id: id) { await viewModel.load(id: id) }
    }
}
