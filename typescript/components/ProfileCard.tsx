import { Image, StyleSheet, Text, View } from 'react-native';
import type { Profile } from '../types/profile';
import { Badge } from './Badge';

// Article 2, section 7.2
export function ProfileCard({ profile }: { profile: Profile }) {
  return (
    <View style={styles.card}>
      {profile.avatarUrl ? (
        <Image source={{ uri: profile.avatarUrl }} style={styles.avatar} />
      ) : (
        <View style={[styles.avatar, styles.placeholder]} />
      )}
      <View style={styles.texts}>
        <Badge label={profile.tag} color="#34c759" />
        <Text style={styles.name}>{profile.name}</Text>
        <Text style={styles.role}>{profile.role}</Text>
      </View>
    </View>
  );
}

const styles = StyleSheet.create({
  card: {
    flexDirection: 'row',
    alignItems: 'center',
    gap: 16,
    padding: 16,
    borderRadius: 20,
    backgroundColor: '#fff',
    // iOS shadow + Android elevation: the two platforms use different properties
    shadowColor: '#000',
    shadowOpacity: 0.1,
    shadowRadius: 4,
    shadowOffset: { width: 0, height: 2 },
    elevation: 3,
  },
  avatar: { width: 72, height: 72, borderRadius: 36 },
  placeholder: { backgroundColor: 'rgba(128,128,128,0.2)' },
  texts: { flex: 1, gap: 4 },
  name: { fontSize: 18, fontWeight: '800' },
  role: { fontSize: 14, color: '#6b6b6b' },
});
