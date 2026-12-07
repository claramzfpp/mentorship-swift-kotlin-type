import SwiftUI

// Article 1, sections 2, 5 and 8 / article 2, section 1

struct Greeting: View {
    var body: some View {
        Text("Hello!")
    }
}

struct CounterView: View {
    @State private var count = 0

    var body: some View {
        Button("Clicks: \(count)") { count += 1 }
    }
}

struct User {
    let name: String
    var nickname: String?

    var label: String { nickname ?? name }
}

enum Tone { case success, error }

enum ViewState<T> {
    case loading
    case success(T)
    case error(String)
}
