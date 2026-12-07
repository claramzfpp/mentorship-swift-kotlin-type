import type { NavigatorScreenParams } from '@react-navigation/native';

// Article 4, sections 3.1 and 6.1. `Filters` is a route like any other, shown as a modal.
export type ProfilesStackParamList = {
  ProfileList: undefined;
  ProfileDetail: { id: string };
  Filters: undefined;
};

// Article 4, section 5
export type TabParamList = {
  ProfilesTab: NavigatorScreenParams<ProfilesStackParamList>;
  Settings: undefined;
};
