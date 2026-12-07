import { StyleSheet, Text, View } from 'react-native';

type BadgeProps = {
  label: string;
  color: string;
};

// Article 2, section 3
export function Badge({ label, color }: BadgeProps) {
  return (
    <View style={[styles.badge, { backgroundColor: color }]}>
      <Text style={styles.label}>{label}</Text>
    </View>
  );
}

const styles = StyleSheet.create({
  // alignSelf keeps the capsule as wide as its text inside a column
  badge: { alignSelf: 'flex-start', paddingHorizontal: 10, paddingVertical: 4, borderRadius: 999 },
  label: { color: '#fff', fontSize: 12, fontWeight: 'bold' },
});
