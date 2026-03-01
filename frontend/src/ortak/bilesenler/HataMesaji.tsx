import React from 'react';
import { Text, StyleSheet, View } from 'react-native';

export const HataMesaji = ({ mesaj }: { mesaj?: string }) => {
  if (!mesaj) {
    return null;
  }
  return (
    <View style={stil.kutu}>
      <Text style={stil.yazi}>{mesaj}</Text>
    </View>
  );
};

const stil = StyleSheet.create({
  kutu: {
    backgroundColor: '#2c203b',
    padding: 10,
    borderRadius: 8,
    marginVertical: 8,
  },
  yazi: { color: '#ffb6c1' },
});
