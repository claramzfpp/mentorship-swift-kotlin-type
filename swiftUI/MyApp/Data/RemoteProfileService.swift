import Foundation

// Article 3, sections 4 and 6.4. The api.example.com API is fictitious:
// to actually run the app, use InMemoryProfileService.
struct RemoteProfileService: ProfileService {
    private let baseURL = URL(string: "https://api.example.com")!
    private let session: URLSession
    private let decoder = JSONDecoder()

    init(session: URLSession = .shared) {
        self.session = session
    }

    func profile(id: String) async throws -> Profile {
        let url = baseURL.appendingPathComponent("profiles/\(id)")
        let dto: ProfileDTO = try await get(url)
        return dto.toDomain()
    }

    func profiles(offset: Int, limit: Int) async throws -> Page<Profile> {
        var components = URLComponents(
            url: baseURL.appendingPathComponent("profiles"),
            resolvingAgainstBaseURL: false
        )!
        components.queryItems = [
            URLQueryItem(name: "offset", value: String(offset)),
            URLQueryItem(name: "limit", value: String(limit))
        ]

        let dto: ProfilePageDTO = try await get(components.url!)
        return Page(
            items: dto.items.map { $0.toDomain() },
            hasMore: offset + dto.items.count < dto.total
        )
    }

    private func get<T: Decodable>(_ url: URL) async throws -> T {
        let (data, response) = try await session.data(from: url)
        guard let http = response as? HTTPURLResponse else { throw ApiError.invalidResponse }
        guard (200..<300).contains(http.statusCode) else { throw ApiError.http(status: http.statusCode) }
        return try decoder.decode(T.self, from: data)
    }
}
