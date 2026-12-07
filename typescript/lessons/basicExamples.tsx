import { useState } from 'react';
import { Button, Text } from 'react-native';

// Article 1, sections 2, 5 and 8 / article 2, section 1

export function Greeting() {
  return <Text>Hello!</Text>;
}

export function Counter() {
  const [count, setCount] = useState(0);
  return <Button title={`Clicks: ${count}`} onPress={() => setCount((c) => c + 1)} />;
}

export type User = {
  name: string;
  nickname?: string | null;
};

export function userLabel(user: User): string {
  return user.nickname ?? user.name;
}

export type Tone = 'success' | 'error';

// Article 1, section 5: a discriminated union, the TypeScript counterpart of an enum with payloads
export type ViewState<T> =
  | { status: 'loading' }
  | { status: 'success'; data: T }
  | { status: 'error'; message: string };
