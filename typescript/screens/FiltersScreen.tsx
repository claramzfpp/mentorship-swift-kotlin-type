import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { Button, Text } from 'react-native';
import { Screen } from '../components/Screen';
import type { ProfilesStackParamList } from '../navigation/types';

type Props = NativeStackScreenProps<ProfilesStackParamList, 'Filters'>;

// Article 4, section 6.1: the modal is a route, closed with goBack()
export function FiltersScreen({ navigation }: Props) {
  return (
    <Screen>
      <Text>Filters (modal = route, article 4 section 6.1)</Text>
      <Button title="Close" onPress={() => navigation.goBack()} />
    </Screen>
  );
}
