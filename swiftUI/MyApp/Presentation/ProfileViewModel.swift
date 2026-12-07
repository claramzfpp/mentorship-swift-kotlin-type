import Foundation
import Observation

// Article 3, section 5.2
@Observable
@MainActor
final class ProfileViewModel {
    private(set) var profile: Profile?
    private(set) var isLoading = false
    private(set) var errorMessage: String?

    private let service: ProfileService

    init(service: ProfileService) {
        self.service = service
    }

    func load(id: String) async {
        isLoading = true
        errorMessage = nil
        defer { if !Task.isCancelled { isLoading = false } }

        do {
            profile = try await service.profile(id: id)
        } catch {
            if !Task.isCancelled {
                errorMessage = "Could not load the profile."
            }
        }
    }
}
