import Foundation
import Observation

// Article 3, section 8.1
@Observable
@MainActor
final class ProfileListViewModel {
    private(set) var profiles: [Profile] = []
    private(set) var isLoading = false        // first page
    private(set) var isLoadingMore = false    // next pages
    private(set) var errorMessage: String?

    private var hasMore = true
    private var nextOffset = 0
    private let pageSize = 20
    private let service: ProfileService

    init(service: ProfileService) {
        self.service = service
    }

    func loadNextPage() async {
        guard !isLoading, !isLoadingMore, hasMore else { return }

        if profiles.isEmpty { isLoading = true } else { isLoadingMore = true }
        errorMessage = nil
        defer {
            isLoading = false
            isLoadingMore = false
        }

        do {
            let page = try await service.profiles(offset: nextOffset, limit: pageSize)
            profiles.append(contentsOf: page.items)
            nextOffset += page.items.count
            hasMore = page.hasMore
        } catch {
            if !Task.isCancelled {
                errorMessage = "Could not load the profiles."
            }
        }
    }

    func loadMoreIfNeeded(current profile: Profile) async {
        guard errorMessage == nil, profile.id == profiles.last?.id else { return }
        await loadNextPage()
    }
}
