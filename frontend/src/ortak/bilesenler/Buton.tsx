import React from 'react';
import { Pressable, Text, StyleSheet, ActivityIndicator } from 'react-native';

interface Props {
  baslik: string;
  onPress: () => void;
  yukleniyor?: boolean;
}

export const Buton = ({ baslik, onPress, yukleniyor }: Props) => (
  <Pressable style={stil.dugme} onPress={onPress} disabled={yukleniyor}>
    {yukleniyor ? (
      <ActivityIndicator color="#fff" />
    ) : (
      <Text style={stil.yazi}>{baslik}</Text>
    )}
  </Pressable>
);

const stil = StyleSheet.create({
  dugme: {
    backgroundColor: '#8e7dff',
    borderRadius: 12,
    paddingVertical: 14,
    alignItems: 'center',
    marginVertical: 8,
  },
  yazi: { color: '#fff', fontWeight: '700', fontSize: 16 },
});
