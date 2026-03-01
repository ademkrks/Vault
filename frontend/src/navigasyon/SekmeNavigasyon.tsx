import React from 'react';
import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';
import { KasaListeEkrani } from '@ozellikler/kasa/KasaListeEkrani';
import { SifreUreticiEkrani } from '@ozellikler/sifreUretici/SifreUreticiEkrani';
import { AyarlarEkrani } from '@ozellikler/ayarlar/AyarlarEkrani';

type SekmeParam = {
  Kasa: undefined;
  Uretici: undefined;
  Ayarlar: undefined;
};

const Tab = createBottomTabNavigator<SekmeParam>();

export const SekmeNavigasyon = () => (
  <Tab.Navigator
    screenOptions={{
      headerShown: false,
      tabBarStyle: { backgroundColor: '#161927', borderTopColor: '#1f2233' },
      tabBarActiveTintColor: '#8e7dff',
      tabBarInactiveTintColor: '#6a728c',
    }}
  >
    <Tab.Screen
      name="Kasa"
      component={KasaListeEkrani}
      options={{ tabBarLabel: 'Kasa' }}
    />
    <Tab.Screen
      name="Uretici"
      component={SifreUreticiEkrani}
      options={{ tabBarLabel: 'Uretici' }}
    />
    <Tab.Screen
      name="Ayarlar"
      component={AyarlarEkrani}
      options={{ tabBarLabel: 'Ayarlar' }}
    />
  </Tab.Navigator>
);
