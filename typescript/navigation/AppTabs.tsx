import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';
import { SettingsScreen } from '../screens/SettingsScreen';
import { ProfilesStack } from './ProfilesStack';
import type { TabParamList } from './types';

const Tab = createBottomTabNavigator<TabParamList>();

// Article 4, section 5. The stack draws its own header, so the tab header is hidden
// (otherwise two bars appear); Settings has no stack, so it turns the header back on.
// No icons: the labels are enough and it avoids an extra dependency.
export function AppTabs() {
  return (
    <Tab.Navigator screenOptions={{ headerShown: false, tabBarIcon: () => null }}>
      <Tab.Screen name="ProfilesTab" component={ProfilesStack} options={{ title: 'Profiles' }} />
      <Tab.Screen name="Settings" component={SettingsScreen} options={{ title: 'Settings', headerShown: true }} />
    </Tab.Navigator>
  );
}
