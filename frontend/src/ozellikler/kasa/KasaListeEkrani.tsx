import React, { useEffect, useState } from 'react';
import {
  FlatList,
  SafeAreaView,
  Text,
  TextInput,
  View,
  StyleSheet,
  TouchableOpacity,
} from 'react-native';
import {
  useDurumuSec,
  useKullaniciDispatch,
} from '@ortak/hooklar/magazaHooklari';
import {
  sifreleriYukle,
  sifreSil,
  sifreEkle,
  favoriDegistir,
} from './kasaDilimi';
import { SifreKart } from './SifreKart';
import { Buton } from '@ortak/bilesenler/Buton';
import { Yukleniyor } from '@ortak/bilesenler/Yukleniyor';

const KasaAyirici = () => <View style={stil.ayirici} />;

const BosKasaMesaji = () => <Text style={stil.bosMesaj}>Hen�z kay�t yok</Text>;

export const KasaListeEkrani = () => {
  const dispatch = useKullaniciDispatch();
  const { kayitlar, yukleniyor } = useDurumuSec((s) => s.kasa);
  const [arama, setArama] = useState('');
  const [baslik, setBaslik] = useState('');
  const [sifre, setSifre] = useState('');

  useEffect(() => {
    dispatch(sifreleriYukle({ arama: '' }));
  }, [dispatch]);

  const ara = () => dispatch(sifreleriYukle({ arama }));

  const ekle = () => {
    dispatch(
      sifreEkle({
        baslik,
        sifre,
        favoriMi: false,
        kullaniciAdi: '',
        url: '',
        kategori: '',
        notlar: '',
      }),
    );
    setBaslik('');
    setSifre('');
  };

  if (yukleniyor && kayitlar.length === 0) {
    return <Yukleniyor />;
  }

  return (
    <SafeAreaView style={stil.kapsayici}>
      <Text style={stil.baslik}>�ifre Kasas�</Text>
      <View style={stil.ust}>
        <TextInput
          placeholder="Ara veya kategori"
          placeholderTextColor="#6a728c"
          style={stil.girdi}
          value={arama}
          onChangeText={setArama}
        />
        <TouchableOpacity onPress={ara} style={stil.araButon}>
          <Text style={stil.araButonYazi}>Ara</Text>
        </TouchableOpacity>
      </View>
      <FlatList
        data={kayitlar}
        keyExtractor={(item) => item.id}
        renderItem={({ item }) => (
          <SifreKart
            kayit={item}
            onSil={() => dispatch(sifreSil(item.id))}
            onFavori={(yeni) =>
              dispatch(favoriDegistir({ id: item.id, favoriMi: yeni }))
            }
          />
        )}
        ItemSeparatorComponent={KasaAyirici}
        ListEmptyComponent={BosKasaMesaji}
      />
      <View style={stil.yeni}>
        <TextInput
          placeholder="Ba�l�k"
          placeholderTextColor="#6a728c"
          style={stil.girdi}
          value={baslik}
          onChangeText={setBaslik}
        />
        <TextInput
          placeholder="�ifre"
          placeholderTextColor="#6a728c"
          style={stil.girdi}
          value={sifre}
          onChangeText={setSifre}
          secureTextEntry
        />
        <Buton baslik="Yeni �ifre Ekle" onPress={ekle} />
      </View>
    </SafeAreaView>
  );
};

const stil = StyleSheet.create({
  kapsayici: { flex: 1, backgroundColor: '#0f111a', padding: 16 },
  baslik: { color: '#fff', fontSize: 24, fontWeight: '800', marginBottom: 12 },
  ust: { flexDirection: 'row', marginBottom: 12 },
  girdi: {
    flex: 1,
    backgroundColor: '#161927',
    color: '#fff',
    paddingHorizontal: 12,
    borderRadius: 10,
    borderWidth: 1,
    borderColor: '#1f2233',
  },
  araButon: {
    marginLeft: 8,
    backgroundColor: '#8e7dff',
    borderRadius: 10,
    paddingHorizontal: 16,
    justifyContent: 'center',
  },
  araButonYazi: { color: '#fff' },
  ayirici: { height: 8 },
  bosMesaj: { color: '#6a728c', textAlign: 'center', marginTop: 40 },
  yeni: { marginTop: 16 },
});
