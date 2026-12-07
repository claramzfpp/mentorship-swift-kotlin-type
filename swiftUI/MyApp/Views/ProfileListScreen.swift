import SwiftUI

// Article 3, section 8.2 + article 4, section 8.2 (item becomes a NavigationLink) and 6.1 (modal)
struct ProfileListScreen: View {
    @State private var viewModel: ProfileListViewModel
    @State private var showFilters = false

    init(service: ProfileService) {
        _viewModel = State(initialValue: ProfileListViewModel(service: service))
    }

    var body: some View {
        ScrollView {
            LazyVStack(spacing: 12) {
                ForEach(viewModel.profiles) { profile in
                    NavigationLink(value: Route.profile(id: profile.id)) {
                        ProfileCard(profile: profile)
                    }
                    .buttonStyle(.plain)
                    .onAppear {
                        Task { await viewModel.loadMoreIfNeeded(current: profile) }
                    }
                }

                if viewModel.isLoadingMore {
                    ProgressView()
                } else if let message = viewModel.errorMessage {
                    Button("\(message) Try again") {
                        Task { await viewModel.loadNextPage() }
                    }
                }
            }
            .padding(16)
        }
        .overlay {
            if viewModel.isLoading { ProgressView() }
        }
        .toolbar {
            Button("Filters") { showFilters = true }
        }
        .sheet(isPresented: $showFilters) {
            FiltersScreen()
        }
        .task {
            // .task runs again when the view reappears: only load if there is no data yet
            if viewModel.profiles.isEmpty { await viewModel.loadNextPage() }
        }
    }
}

struct FiltersScreen: View {
    @Environment(\.dismiss) private var dismiss

    var body: some View {
        NavigationStack {
            Text("Filters (modal = view state, article 4 section 6.1)")
                .navigationTitle("Filters")
                .toolbar { Button("Close") { dismiss() } }
        }
    }
}
