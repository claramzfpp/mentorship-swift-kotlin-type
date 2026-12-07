import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { ActivityIndicator, Text } from 'react-native';
import { ProfileCard } from '../components/ProfileCard';
import { Screen } from '../components/Screen';
import { useProfile } from '../hooks/useProfile';
import type { ProfilesStackParamList } from '../navigation/types';

type Props = NativeStackScreenProps<ProfilesStackParamList, 'ProfileDetail'>;

// Article 3, section 5.2 + article 4, section 3.2: the route carries only the id.
export function ProfileDetailScreen({ route }: Props) {
  const { id } = route.params;
  const { profile, loading, error } = useProfile(id);

  return (
    <Screen>
      {loading ? (
        <ActivityIndicator size="large" />
      ) : error ? (
        <Text>{error}</Text>
      ) : profile ? (
        <ProfileCard profile={profile} />
      ) : null}
    </Screen>
  );
}
