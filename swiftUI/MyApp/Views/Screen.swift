import SwiftUI

// Article 2, section 4: the SwiftUI equivalent of `children`
struct Screen<Content: View>: View {
    private let content: Content

    init(@ViewBuilder content: () -> Content) {
        self.content = content()
    }

    var body: some View {
        content
            .padding(16)
            .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .top)
    }
}

#Preview {
    Screen { Text("Content") }
}
