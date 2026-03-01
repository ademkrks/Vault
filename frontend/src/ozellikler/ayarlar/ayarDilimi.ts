import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import * as Keychain from 'react-native-keychain';
import istemci from '@servisler/istemci';

interface AyarDurumu {
  biyometrikAcik: boolean;
  yukleniyor: boolean;
  mesaj?: string;
}

const baslangic: AyarDurumu = { biyometrikAcik: false, yukleniyor: false };

export const biyometrikGirisKontrolEt = createAsyncThunk<boolean>(
  'ayarlar/biyometrikKontrol',
  async () => {
    const tipler = await Keychain.getSupportedBiometryType();
    return !!tipler;
  },
);

export const tumVerileriSil = createAsyncThunk<void>(
  'ayarlar/tumVeriler',
  async () => {
    await istemci.delete('/api/kasa/hepsi');
  },
);

const ayarDilimi = createSlice({
  name: 'ayarlar',
  initialState: baslangic,
  reducers: {
    biyometriDegistir(state, action) {
      state.biyometrikAcik = action.payload;
    },
  },
  extraReducers: (builder) => {
    builder
      .addCase(biyometrikGirisKontrolEt.fulfilled, (state, action) => {
        state.biyometrikAcik = action.payload;
      })
      .addCase(tumVerileriSil.fulfilled, (state) => {
        state.mesaj = 'Tüm veriler silindi';
      });
  },
});

export const { biyometriDegistir } = ayarDilimi.actions;
export default ayarDilimi.reducer;
