import Foundation

// Article 3, section 3
struct ProfileDTO: Decodable {
    let id: String
    let fullName: String
    let jobTitle: String
    let tag: String
    let avatarUrl: String

    enum CodingKeys: String, CodingKey {
        case id, tag
        case fullName = "full_name"
        case jobTitle = "job_title"
        case avatarUrl = "avatar_url"
    }

    func toDomain() -> Profile {
        Profile(id: id, name: fullName, role: jobTitle, tag: tag, avatarURL: URL(string: avatarUrl))
    }
}

struct ProfilePageDTO: Decodable {
    let items: [ProfileDTO]
    let total: Int
}
