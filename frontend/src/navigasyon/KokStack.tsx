import React from 'react';
import { createNativeStackNavigator } from '@react-navigation/native-stack';
import { KimlikEkrani } from '@ozellikler/kimlikDogrulama/KimlikEkrani';
import { SekmeNavigasyon } from './SekmeNavigasyon';
import { useDurumuSec } from '@ortak/hooklar/magazaHooklari';

type KokStackParam = {
  Kimlik: undefined;
  Uygulama: undefined;
};

const Stack = createNativeStackNavigator<KokStackParam>();

export const KokStack = () => {
  const kullanici = useDurumuSec((s) => s.kimlik.kullanici);
  return (
    <Stack.Navigator screenOptions={{ headerShown: false }}>
      {kullanici ? (
        <Stack.Screen name="Uygulama" component={SekmeNavigasyon} />
      ) : (
        <Stack.Screen name="Kimlik" component={KimlikEkrani} />
      )}
    </Stack.Navigator>
  );
};
