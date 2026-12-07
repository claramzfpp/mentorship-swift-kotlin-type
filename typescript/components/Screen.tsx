import type { ReactNode } from 'react';
import { StyleSheet, View } from 'react-native';

// Article 2, section 4: `children` is the React equivalent of SwiftUI's @ViewBuilder content
export function Screen({ children }: { children: ReactNode }) {
  return <View style={styles.screen}>{children}</View>;
}

const styles = StyleSheet.create({
  screen: { flex: 1, padding: 16 },
});
