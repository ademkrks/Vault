import React, { useState } from 'react';
import { SafeAreaView, Text, StyleSheet, View } from 'react-native';
import { sifreGuclulukHesapla } from '@ortak/utils/sifreGucluluk';
import { Buton } from '@ortak/bilesenler/Buton';
import istemci from '@servisler/istemci';

export const SifreUreticiEkrani = () => {
  const [sifre, setSifre] = useState('');

  const uret = async () => {
    const yanit = await istemci.get('/api/yardimci/sifre-uret');
    setSifre(yanit.data.sifre);
  };

  return (
    <SafeAreaView style={stil.kapsayici}>
      <Text style={stil.baslik}>Güçlü Şifre Üret</Text>
      <View style={stil.kutu}>
        <Text style={stil.sifre}>
          {sifre || 'Üretilmiş şifre burada görünecek'}
        </Text>
        <Text style={stil.gucluluk}>
          Güç: {sifre ? sifreGuclulukHesapla(sifre) : 0}/10
        </Text>
        <Buton baslik="Şifre Üret" onPress={uret} />
      </View>
    </SafeAreaView>
  );
};

const stil = StyleSheet.create({
  kapsayici: { flex: 1, backgroundColor: '#0f111a', padding: 16 },
  baslik: { color: '#fff', fontSize: 24, fontWeight: '800', marginBottom: 12 },
  kutu: {
    backgroundColor: '#161927',
    borderRadius: 12,
    padding: 16,
    borderWidth: 1,
    borderColor: '#1f2233',
  },
  sifre: { color: '#8e7dff', fontSize: 20, fontWeight: '700' },
  gucluluk: { color: '#6a728c', marginTop: 8 },
});
