import React from 'react';
import { Text, View, StyleSheet, TouchableOpacity } from 'react-native';
import { KasaKaydi } from './kasaTipleri';

interface Props {
  kayit: KasaKaydi;
  onSil: () => void;
  onFavori: (yeni: boolean) => void;
}

export const SifreKart = ({ kayit, onSil, onFavori }: Props) => (
  <View style={stil.kutu}>
    <View style={stil.icerik}>
      <Text style={stil.baslik}>{kayit.baslik}</Text>
      <Text style={stil.alt}>{kayit.kullaniciAdi}</Text>
      <Text style={stil.sifre}>{kayit.sifre}</Text>
    </View>
    <TouchableOpacity
      onPress={() => onFavori(!kayit.favoriMi)}
      style={stil.favoriButon}
    >
      <Text style={[stil.yildiz, kayit.favoriMi && stil.yildizAktif]}>
        {'\u2605'}
      </Text>
    </TouchableOpacity>
    <TouchableOpacity onPress={onSil}>
      <Text style={stil.sil}>Sil</Text>
    </TouchableOpacity>
  </View>
);

const stil = StyleSheet.create({
  kutu: {
    backgroundColor: '#161927',
    borderRadius: 12,
    padding: 14,
    borderWidth: 1,
    borderColor: '#1f2233',
    flexDirection: 'row',
  },
  icerik: { flex: 1 },
  favoriButon: { marginRight: 12 },
  baslik: { color: '#fff', fontSize: 18, fontWeight: '700' },
  alt: { color: '#6a728c', marginTop: 2 },
  sifre: { color: '#8e7dff', marginTop: 6 },
  yildiz: { color: '#444b63', fontSize: 18 },
  yildizAktif: { color: '#ffb84d' },
  sil: { color: '#ff6b6b', fontWeight: '700' },
});
