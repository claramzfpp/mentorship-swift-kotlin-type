# From Native to React Native: A Series of Technical Comparisons

This repository holds the code that accompanies a series comparing three ways of building mobile interfaces: **SwiftUI** (iOS), **Jetpack Compose** (Android) and **React Native with TypeScript** (cross-platform). Each text takes an everyday development topic, such as components, state, lists and navigation, and shows how each approach solves it.

The goal is to be a **translation guide** between mental models. If you already know one of the platforms, you will find a familiar starting point and see where the equivalent is direct, where only the syntax changes, and where the concept itself changes.

## Repository structure

| Folder        | Stack                                  |
| ------------- | -------------------------------------- |
| `swiftUI/`    | Swift + SwiftUI (iOS, Xcode project)   |
| `kotlin/`     | Kotlin + Jetpack Compose (Android, Gradle) |
| `typescript/` | React Native + TypeScript (Expo)       |

## The series

The texts are written in Portuguese and published on Notion:

1. [Comparativo técnico: SwiftUI (Swift), Jetpack Compose (Kotlin) e React Native (TypeScript)](https://app.notion.com/p/3f3302a4c0a080ab9e72e7e997f012e1)
2. [Componentes e styling: React Native, SwiftUI e Jetpack Compose](https://app.notion.com/p/3f4302a4c0a080d88d22fb1b4b635bc5)
3. [Chamadas de API: camada de serviço e paginação em React Native, SwiftUI e Jetpack Compose](https://app.notion.com/p/401302a4c0a08063ba7ef254ea1509c1)
4. [Navegação: pilha, abas e parâmetros em React Native, SwiftUI e Jetpack Compose](https://app.notion.com/p/415302a4c0a0808d98c2c91fde38757f)

## Who this is for

- iOS or Android developers who want to learn React Native without starting from scratch.
- React Native developers who want to understand the equivalent native foundations.
- Teams evaluating one of the approaches who need an objective reference.

You do not need to master all three stacks. The texts assume familiarity with **at least one** of them and explain the concepts of the others where they first appear.

## How to read the texts

**Format conventions**

- Numbered sections with comparison tables.
- Code blocks labeled by framework, with equivalent examples.
- "Points of attention" sections flag differences that commonly cause mistakes.

**Languages and frameworks.** Swift, Kotlin and TypeScript are languages. SwiftUI, Jetpack Compose and React Native are UI frameworks. The texts treat each layer separately whenever the distinction matters.

**Technical terms.** Established English terms (*props*, *children*, *modifiers*, *state hoisting*) are kept and explained on first use.

## Origin and credits

The texts are based on the mentorship *From Native to React Native*, led by **Caio Silva**, in which the languages and frameworks are compared and React Native is taught from native knowledge. The structure of each class guides the topics of the series and the comparison with SwiftUI and Jetpack Compose.

## Versions and corrections

All three ecosystems evolve quickly, and behavior changes between versions. Each text states the versions used in its examples. If something is outdated, inaccurate, or behaves differently in your experience, contributions are welcome. The purpose is to build a useful reference for the community, and **it only gets better with review**.

## References

- [Introduction · React Native](https://reactnative.dev/docs/getting-started)
- [Get Started - Swift - Apple Developer](https://developer.apple.com/swift/get-started/)
- [Introducing SwiftUI | Apple Developer Documentation](https://developer.apple.com/tutorials/swiftui)
- [Get started with Kotlin | Kotlin](https://kotlinlang.org/docs/getting-started.html)
- [Build your first app | Get started | Android Developers](https://developer.android.com/get-started/overview)
