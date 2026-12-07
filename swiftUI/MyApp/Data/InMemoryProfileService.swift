import Foundation

/// Fake server so the example runs without a network: 134 profiles (the `total` from article 3)
/// with simulated latency. The first fetch at `failOnceAtOffset` fails once,
/// so you can see the "Try again" footer.
final class InMemoryProfileService: ProfileService {
    private let all: [Profile]
    private let latency: Duration
    private let failOnceAtOffset: Int?
    private var alreadyFailed = false

    init(total: Int = 134, latency: Duration = .milliseconds(500), failOnceAtOffset: Int? = 40) {
        let names = ["Marina Costa", "Caio Silva", "Ana Souza", "Bruno Lima", "Carla Dias", "Diego Alves"]
        let roles = ["Software engineer", "Designer", "Tech Lead", "QA", "Product Manager"]
        let tags = ["Mentor", "Mentee", "Guest"]
        self.all = (0..<total).map { i in
            Profile(
                id: String(i),
                name: "\(names[i % names.count]) #\(i)",
                role: roles[i % roles.count],
                tag: tags[i % tags.count],
                avatarURL: nil // no network: ProfileCard shows the placeholder
            )
        }
        self.latency = latency
        self.failOnceAtOffset = failOnceAtOffset
    }

    func profile(id: String) async throws -> Profile {
        try await Task.sleep(for: latency)
        guard let found = all.first(where: { $0.id == id }) else { throw ApiError.http(status: 404) }
        return found
    }

    func profiles(offset: Int, limit: Int) async throws -> Page<Profile> {
        try await Task.sleep(for: latency)
        if offset == failOnceAtOffset, !alreadyFailed {
            alreadyFailed = true
            throw ApiError.http(status: 503)
        }
        let items = Array(all.dropFirst(offset).prefix(limit))
        return Page(items: items, hasMore: offset + items.count < all.count)
    }
}
