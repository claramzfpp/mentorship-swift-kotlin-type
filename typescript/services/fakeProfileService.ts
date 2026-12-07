import type { Page } from '../types/page';
import type { Profile } from '../types/profile';
import { ApiError } from './apiError';
import type { ProfileService } from './profileService';

const NAMES = ['Marina Costa', 'Caio Silva', 'Ana Souza', 'Bruno Lima', 'Carla Dias', 'Diego Alves'];
const ROLES = ['Software engineer', 'Designer', 'Tech Lead', 'QA', 'Product Manager'];
const TAGS = ['Mentor', 'Mentee', 'Guest'];

type Options = {
  total?: number;
  latencyMs?: number;
  failOnceAtOffset?: number | null;
};

// Resolves after `ms`, or rejects with an AbortError as `fetch` would.
function delay(ms: number, signal?: AbortSignal): Promise<void> {
  return new Promise((resolve, reject) => {
    if (signal?.aborted) {
      reject(new DOMException('Aborted', 'AbortError'));
      return;
    }
    const onAbort = () => {
      clearTimeout(timer);
      reject(new DOMException('Aborted', 'AbortError'));
    };
    const timer = setTimeout(() => {
      signal?.removeEventListener('abort', onAbort);
      resolve();
    }, ms);
    signal?.addEventListener('abort', onAbort, { once: true });
  });
}

/**
 * Fake server so the example runs without a network: 134 profiles (the `total` from article 3)
 * with simulated latency. The first fetch at `failOnceAtOffset` fails once,
 * so the "Try again" footer can be seen.
 */
export function createFakeProfileService({
  total = 134,
  latencyMs = 500,
  failOnceAtOffset = 40,
}: Options = {}): ProfileService {
  const all: Profile[] = Array.from({ length: total }, (_, i) => ({
    id: String(i),
    name: `${NAMES[i % NAMES.length]} #${i}`,
    role: ROLES[i % ROLES.length],
    tag: TAGS[i % TAGS.length],
    avatarUrl: null, // no network: ProfileCard shows the placeholder
  }));
  let alreadyFailed = false;

  return {
    async getProfile(id, signal) {
      await delay(latencyMs, signal);
      const found = all.find((p) => p.id === id);
      if (!found) throw new ApiError(404);
      return found;
    },

    async getProfiles(offset, limit, signal): Promise<Page<Profile>> {
      await delay(latencyMs, signal);
      if (offset === failOnceAtOffset && !alreadyFailed) {
        alreadyFailed = true;
        throw new ApiError(503);
      }
      const items = all.slice(offset, offset + limit);
      return { items, hasMore: offset + items.length < all.length };
    },
  };
}
