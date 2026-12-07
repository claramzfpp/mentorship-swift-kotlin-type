import type { Profile } from '../types/profile';
import type { ProfileDto } from '../types/profileDto';

// Article 3, section 3
export function toProfile(dto: ProfileDto): Profile {
  return {
    id: dto.id,
    name: dto.full_name,
    role: dto.job_title,
    tag: dto.tag,
    avatarUrl: dto.avatar_url || null,
  };
}
