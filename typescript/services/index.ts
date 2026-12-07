import { createFakeProfileService } from './fakeProfileService';
import type { ProfileService } from './profileService';

// The single place that decides which implementation the app uses.
// Swap for `remoteProfileService` (./profileService) once a real API exists.
export const profileService: ProfileService = createFakeProfileService();
