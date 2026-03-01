import React, { useState } from 'react';
import {
  View,
  Text,
  TextInput,
  StyleSheet,
  TouchableOpacity,
} from 'react-native';
import { useMagazaDispatch } from '../kimlikDogrulama/kimlikHook';
import { pinGirisiYap, kayitVeGiris } from './kimlikDilimi';
import { useDurumuSec } from '@ortak/hooklar/magazaHooklari';
import { Buton } from '@ortak/bilesenler/Buton';
import { HataMesaji } from '@ortak/bilesenler/HataMesaji';

export const KimlikEkrani = () => {
  const dispatch = useMagazaDispatch();
  const { yukleniyor, hata } = useDurumuSec((s) => s.kimlik);
  const [email, setEmail] = useState('');
  const [adSoyad, setAdSoyad] = useState('');
  const [pin, setPin] = useState('');
  const [yeniKullanici, setYeniKullanici] = useState(false);

  const devamEt = () => {
    if (yeniKullanici) {
      dispatch(kayitVeGiris({ email, adSoyad, pin }));
    } else {
      dispatch(pinGirisiYap({ email, pin }));
    }
  };

  return (
    <View style={stil.kapsayici}>
      <Text style={stil.baslik}>KasaVault</Text>
      <Text style={stil.aciklama}>6 haneli PIN ile giriş</Text>
      <TextInput
        value={email}
        onChangeText={setEmail}
        placeholder="E-posta"
        style={stil.girdi}
        autoCapitalize="none"
      />
      {yeniKullanici && (
        <TextInput
          value={adSoyad}
          onChangeText={setAdSoyad}
          placeholder="Ad Soyad"
          style={stil.girdi}
        />
      )}
      <TextInput
        value={pin}
        onChangeText={setPin}
        placeholder="PIN"
        style={stil.girdi}
        secureTextEntry
        maxLength={6}
        keyboardType="number-pad"
      />
      <HataMesaji mesaj={hata} />
      <Buton
        baslik={yeniKullanici ? 'Kaydol ve Gir' : 'Giriş Yap'}
        onPress={devamEt}
        yukleniyor={yukleniyor}
      />
      <TouchableOpacity onPress={() => setYeniKullanici(!yeniKullanici)}>
        <Text style={stil.alt}>
          {yeniKullanici ? 'Zaten hesabın var mı?' : 'Yeni hesap oluştur'}
        </Text>
      </TouchableOpacity>
    </View>
  );
};

const stil = StyleSheet.create({
  kapsayici: {
    flex: 1,
    padding: 20,
    justifyContent: 'center',
    backgroundColor: '#0f111a',
  },
  baslik: { fontSize: 32, fontWeight: '800', color: '#fff', marginBottom: 8 },
  aciklama: { color: '#b8bed2', marginBottom: 16 },
  girdi: {
    backgroundColor: '#161927',
    color: '#fff',
    borderRadius: 12,
    padding: 14,
    marginBottom: 12,
    borderWidth: 1,
    borderColor: '#1f2233',
  },
  alt: { color: '#8e7dff', textAlign: 'center', marginTop: 12 },
});
