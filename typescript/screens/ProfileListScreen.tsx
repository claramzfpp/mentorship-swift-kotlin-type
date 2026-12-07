import type { NativeStackScreenProps } from '@react-navigation/native-stack';
import { useLayoutEffect } from 'react';
import { ActivityIndicator, Button, FlatList, Pressable, StyleSheet, Text } from 'react-native';
import { ProfileCard } from '../components/ProfileCard';
import { useProfileList } from '../hooks/useProfileList';
import type { ProfilesStackParamList } from '../navigation/types';

type Props = NativeStackScreenProps<ProfilesStackParamList, 'ProfileList'>;

// Article 3, section 8.2 + article 4, sections 8.2 (item opens the detail) and 6.1 (modal)
export function ProfileListScreen({ navigation }: Props) {
  const { profiles, loading, loadingMore, error, loadMore, retry } = useProfileList();

  useLayoutEffect(() => {
    navigation.setOptions({
      headerRight: () => <Button title="Filters" onPress={() => navigation.navigate('Filters')} />,
    });
  }, [navigation]);

  if (loading) {
    return <ActivityIndicator size="large" style={styles.center} />;
  }

  return (
    <FlatList
      data={profiles}
      keyExtractor={(item) => item.id}
      renderItem={({ item }) => (
        <Pressable onPress={() => navigation.navigate('ProfileDetail', { id: item.id })}>
          <ProfileCard profile={item} />
        </Pressable>
      )}
      contentContainerStyle={styles.list}
      onEndReached={loadMore}
      onEndReachedThreshold={0.5}
      ListFooterComponent={
        loadingMore ? (
          <ActivityIndicator style={styles.footer} />
        ) : error ? (
          <Pressable onPress={retry} style={styles.footer}>
            <Text>{error} Try again</Text>
          </Pressable>
        ) : undefined
      }
    />
  );
}

const styles = StyleSheet.create({
  center: { flex: 1 },
  list: { padding: 16, gap: 12 },
  footer: { padding: 16, alignItems: 'center' },
});
