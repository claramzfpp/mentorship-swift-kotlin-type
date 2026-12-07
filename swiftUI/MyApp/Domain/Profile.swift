import Foundation

// Article 2, section 7.1
struct Profile: Identifiable, Hashable {
    let id: String
    let name: String
    let role: String
    let tag: String
    let avatarURL: URL?
}

// Article 3, section 6.4
struct Page<T> {
    let items: [T]
    let hasMore: Bool
}
