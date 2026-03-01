import React from 'react';
import {
  SafeAreaView,
  Switch,
  Text,
  StyleSheet,
  View,
  Alert,
} from 'react-native';
import {
  useDurumuSec,
  useKullaniciDispatch,
} from '@ortak/hooklar/magazaHooklari';
import { biyometriDegistir, tumVerileriSil } from './ayarDilimi';
import { cikisYap } from '@ozellikler/kimlikDogrulama/kimlikDilimi';
import { Buton } from '@ortak/bilesenler/Buton';

export const AyarlarEkrani = () => {
  const dispatch = useKullaniciDispatch();
  const { biyometrikAcik } = useDurumuSec((s) => s.ayarlar);

  const tumunuSil = () =>
    Alert.alert('Tum veriler silinsin mi?', 'Bu islem geri alinamaz', [
      { text: 'Vazgec' },
      {
        text: 'Sil',
        style: 'destructive',
        onPress: () => dispatch(tumVerileriSil()),
      },
    ]);

  return (
    <SafeAreaView style={stil.kapsayici}>
      <Text style={stil.baslik}>Ayarlar</Text>
      <View style={stil.satir}>
        <Text style={stil.yazi}>Biyometrik Giris</Text>
        <Switch
          value={biyometrikAcik}
          onValueChange={(v) => {
            dispatch(biyometriDegistir(v));
          }}
        />
      </View>
      <Buton baslik="Oturumu Kapat" onPress={() => dispatch(cikisYap())} />
      <Buton baslik="Tum Verileri Sil" onPress={tumunuSil} />
    </SafeAreaView>
  );
};

const stil = StyleSheet.create({
  kapsayici: { flex: 1, backgroundColor: '#0f111a', padding: 16 },
  baslik: { color: '#fff', fontSize: 24, fontWeight: '800', marginBottom: 12 },
  satir: {
    backgroundColor: '#161927',
    borderRadius: 12,
    borderWidth: 1,
    borderColor: '#1f2233',
    padding: 14,
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    marginBottom: 16,
  },
  yazi: { color: '#fff', fontSize: 16 },
});
