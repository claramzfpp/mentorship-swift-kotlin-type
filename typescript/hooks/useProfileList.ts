import { useCallback, useEffect, useRef, useState } from 'react';
import { profileService } from '../services';
import type { Profile } from '../types/profile';

const PAGE_SIZE = 20;

// Article 3, sections 6.4 to 6.6 and 8.1
export function useProfileList() {
  const [profiles, setProfiles] = useState<Profile[]>([]);
  const [loading, setLoading] = useState(false); // first page
  const [loadingMore, setLoadingMore] = useState(false); // next pages
  const [error, setError] = useState<string | null>(null);

  // Refs, not state: they are not drawn, and guards must see the latest value synchronously.
  const nextOffset = useRef(0);
  const hasMore = useRef(true);
  const inFlight = useRef(false);
  const controller = useRef<AbortController | null>(null);

  const loadNextPage = useCallback(async () => {
    // Guards: has more? / one request at a time (article 3, section 6.6)
    if (!hasMore.current || inFlight.current) return;
    inFlight.current = true;

    const isFirstPage = nextOffset.current === 0;
    if (isFirstPage) setLoading(true);
    else setLoadingMore(true);
    setError(null);

    const abort = new AbortController();
    controller.current = abort;

    try {
      const page = await profileService.getProfiles(nextOffset.current, PAGE_SIZE, abort.signal);
      // Accumulate with the functional setter (article 3, section 6.5)
      setProfiles((current) => [...current, ...page.items]);
      nextOffset.current += page.items.length; // only advances on success
      hasMore.current = page.hasMore;
    } catch {
      if (abort.signal.aborted) return;
      // The error keeps the list; there is no automatic retry (article 3, section 6.6)
      setError('Could not load the profiles.');
    } finally {
      // After an abort the cleanup already released the guard (and a newer request may own it)
      if (!abort.signal.aborted) {
        inFlight.current = false;
        setLoading(false);
        setLoadingMore(false);
      }
    }
  }, []);

  // Initial load, plus cleanup on unmount.
  useEffect(() => {
    loadNextPage();
    return () => {
      controller.current?.abort();
      controller.current = null;
      inFlight.current = false; // lets a remount (e.g. StrictMode) start over
    };
  }, [loadNextPage]);

  // The end-of-list trigger keeps firing while the footer is visible,
  // so it must not retry after a failure: only `retry` does.
  const loadMore = useCallback(() => {
    if (error) return;
    loadNextPage();
  }, [error, loadNextPage]);

  return { profiles, loading, loadingMore, error, loadMore, retry: loadNextPage };
}
