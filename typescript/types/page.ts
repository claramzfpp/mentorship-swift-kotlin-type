// Article 3, section 6.4
export type Page<T> = {
  items: T[];
  hasMore: boolean;
};
