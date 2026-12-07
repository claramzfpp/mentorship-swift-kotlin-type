import type { Page } from '../types/page';
import type { Profile } from '../types/profile';
import type { ProfileDto, ProfilePageDto } from '../types/profileDto';
import { ApiError } from './apiError';
import { toProfile } from './mappers';

// Article 3, section 4: the contract the screens depend on.
export type ProfileService = {
  getProfile(id: string, signal?: AbortSignal): Promise<Profile>;
  getProfiles(offset: number, limit: number, signal?: AbortSignal): Promise<Page<Profile>>;
};

const BASE_URL = 'https://api.example.com';

// `fetch` only rejects on network failure; a 404 or 500 resolves normally,
// so the status must be checked by hand (article 3, section 2).
async function request<T>(path: string, signal?: AbortSignal): Promise<T> {
  const response = await fetch(`${BASE_URL}${path}`, { signal });
  if (!response.ok) {
    throw new ApiError(response.status);
  }
  return (await response.json()) as T;
}

// Article 3, sections 4 and 6.4. The api.example.com API is fictitious:
// the app uses the fake service from services/index.ts.
export const remoteProfileService: ProfileService = {
  async getProfile(id, signal) {
    const dto = await request<ProfileDto>(`/profiles/${encodeURIComponent(id)}`, signal);
    return toProfile(dto);
  },

  async getProfiles(offset, limit, signal) {
    const dto = await request<ProfilePageDto>(`/profiles?offset=${offset}&limit=${limit}`, signal);
    return {
      items: dto.items.map(toProfile),
      hasMore: offset + dto.items.length < dto.total,
    };
  },
};
