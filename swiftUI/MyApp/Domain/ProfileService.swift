import Foundation

// Article 3, section 4
enum ApiError: Error {
    case http(status: Int)
    case invalidResponse
}

protocol ProfileService {
    func profile(id: String) async throws -> Profile
    func profiles(offset: Int, limit: Int) async throws -> Page<Profile>
}
