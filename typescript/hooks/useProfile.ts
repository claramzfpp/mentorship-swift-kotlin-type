import { useEffect, useState } from 'react';
import { profileService } from '../services';
import type { Profile } from '../types/profile';

// Article 3, section 5.2
export function useProfile(id: string) {
  const [profile, setProfile] = useState<Profile | null>(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState<string | null>(null);

  useEffect(() => {
    const controller = new AbortController();

    async function load() {
      try {
        setLoading(true);
        setError(null);
        setProfile(await profileService.getProfile(id, controller.signal));
      } catch {
        // An aborted request is not an error to show (article 3, section 5.2)
        if (controller.signal.aborted) return;
        setError('Could not load the profile.');
      } finally {
        // `finally` also runs after the `return` in `catch`, hence the second check
        if (!controller.signal.aborted) setLoading(false);
      }
    }

    load();
    return () => controller.abort();
  }, [id]);

  return { profile, loading, error };
}
