import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { FiltersScreen } from '../screens/FiltersScreen';
import { ProfileDetailScreen } from '../screens/ProfileDetailScreen';
import { ProfileListScreen } from '../screens/ProfileListScreen';
import type { ProfilesStackParamList } from './types';

const Stack = createNativeStackNavigator<ProfilesStackParamList>();

// Article 4, sections 3.1 and 6.1
export function ProfilesStack() {
  return (
    <Stack.Navigator>
      <Stack.Screen name="ProfileList" component={ProfileListScreen} options={{ title: 'Profiles' }} />
      <Stack.Screen name="ProfileDetail" component={ProfileDetailScreen} options={{ title: 'Profile' }} />
      <Stack.Screen
        name="Filters"
        component={FiltersScreen}
        options={{ title: 'Filters', presentation: 'modal' }}
      />
    </Stack.Navigator>
  );
}
