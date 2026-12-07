# MentorshipApp (React Native + TypeScript, Expo)

Same app as the SwiftUI version: paginated profile list, detail, filters modal,
Settings showcase and the `myapp://profiles/42` deep link. Data comes from a fake in-memory
service (`services/index.ts`); a fetch-based real service is in `services/profileService.ts`.

```bash
npm install
npx expo start      # then press i / a, or scan the QR code with Expo Go
npm run typecheck   # tsc --noEmit
```

Deep link test (simulator running): `npx uri-scheme open myapp://profiles/42 --ios`
