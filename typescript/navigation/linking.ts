import type { LinkingOptions } from '@react-navigation/native';
import type { TabParamList } from './types';

// Article 4, section 6.2: myapp://profiles/42 opens the Profiles tab with the full stack.
export const linking: LinkingOptions<TabParamList> = {
  prefixes: ['myapp://'],
  config: {
    screens: {
      ProfilesTab: {
        initialRouteName: 'ProfileList', // the list stays behind the detail
        screens: {
          ProfileList: 'profiles',
          ProfileDetail: 'profiles/:id',
        },
      },
      Settings: 'settings',
    },
  },
};
