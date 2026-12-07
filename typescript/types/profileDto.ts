// Article 3, section 3. The wire format uses snake_case; the domain type does not.
export type ProfileDto = {
  id: string;
  full_name: string;
  job_title: string;
  tag: string;
  avatar_url: string;
};

export type ProfilePageDto = {
  items: ProfileDto[];
  total: number;
};
