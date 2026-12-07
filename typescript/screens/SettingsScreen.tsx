import type { ReactNode } from 'react';
import { ScrollView, StyleSheet, Text, View } from 'react-native';
import { Badge } from '../components/Badge';
import { Screen } from '../components/Screen';
import { Counter, Greeting, userLabel, type User } from '../lessons/basicExamples';

function Section({ title, children }: { title: string; children: ReactNode }) {
  return (
    <View style={styles.section}>
      <Text style={styles.caption}>{title}</Text>
      {children}
    </View>
  );
}

const user: User = { name: 'Marina', nickname: null };

// "Settings" tab (article 4) + showcase of the small examples from articles 1 and 2
export function SettingsScreen() {
  return (
    <ScrollView>
      <Screen>
        <View style={styles.sections}>
          <Section title="Greeting (article 2, section 1)">
            <Greeting />
          </Section>
          <Section title="Counter with useState (article 1, section 2)">
            <Counter />
          </Section>
          <Section title="Badge with props (article 2, section 3)">
            <View style={styles.row}>
              <Badge label="new" color="#34c759" />
              <Badge label="error" color="#ff3b30" />
            </View>
          </Section>
          <Section title="padding vs margin (article 2, section 5.3)">
            <View style={styles.row}>
              {/* padding is inside the background; margin is outside it */}
              <Text style={[styles.box, { padding: 16 }]}>A</Text>
              <Text style={[styles.box, { margin: 16 }]}>A</Text>
            </View>
          </Section>
          <Section title="Label on the left, value on the right (article 2, section 6.3)">
            <View style={styles.row}>
              <Text style={styles.grow}>Name</Text>
              <Text>Value</Text>
            </View>
          </Section>
          <Section title="Model and nullability (article 1, section 8)">
            <Text>{userLabel(user)}</Text>
          </Section>
        </View>
      </Screen>
    </ScrollView>
  );
}

const styles = StyleSheet.create({
  sections: { gap: 24 },
  section: { gap: 8 },
  caption: { fontSize: 12, color: '#6b6b6b' },
  row: { flexDirection: 'row', alignItems: 'center', gap: 8 },
  grow: { flex: 1 },
  box: { backgroundColor: '#3b82f6', color: '#fff' },
});
