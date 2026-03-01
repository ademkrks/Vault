import React from 'react';
import { ActivityIndicator, View, StyleSheet } from 'react-native';

export const Yukleniyor = () => (
  <View style={stil.kapsayici}>
    <ActivityIndicator size="large" color="#8e7dff" />
  </View>
);

const stil = StyleSheet.create({
  kapsayici: { flex: 1, alignItems: 'center', justifyContent: 'center' },
});
