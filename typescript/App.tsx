import { NavigationContainer } from '@react-navigation/native';
import { StatusBar } from 'expo-status-bar';
import { AppTabs } from './navigation/AppTabs';
import { linking } from './navigation/linking';

// Article 4, section 8.1: a single NavigationContainer at the root, with deep linking
export default function App() {
  return (
    <NavigationContainer linking={linking}>
      <AppTabs />
      <StatusBar style="auto" />
    </NavigationContainer>
  );
}
