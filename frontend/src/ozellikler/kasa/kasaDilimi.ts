import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import istemci from '@servisler/istemci';
import { KasaKaydi } from './kasaTipleri';

interface KasaDurumu {
  kayitlar: KasaKaydi[];
  yukleniyor: boolean;
  hata?: string;
}

const baslangic: KasaDurumu = { kayitlar: [], yukleniyor: false };

export const sifreleriYukle = createAsyncThunk<KasaKaydi[], { arama?: string }>(
  'kasa/sifreleriYukle',
  async ({ arama }) => {
    const yanit = await istemci.get('/api/kasa', {
      params: arama ? { q: arama } : {},
    });
    return yanit.data;
  },
);

export const sifreEkle = createAsyncThunk<
  KasaKaydi,
  Omit<KasaKaydi, 'id' | 'guncellemeTarihi'>
>('kasa/sifreEkle', async (veri) => {
  const yanit = await istemci.post('/api/kasa', veri);
  return yanit.data;
});

export const sifreDuzenle = createAsyncThunk<
  KasaKaydi,
  { id: string; veri: Partial<KasaKaydi> }
>('kasa/sifreDuzenle', async ({ id, veri }) => {
  const yanit = await istemci.patch(`/api/kasa/${id}`, veri);
  return yanit.data;
});

export const favoriDegistir = createAsyncThunk<
  KasaKaydi,
  { id: string; favoriMi: boolean }
>('kasa/favoriDegistir', async ({ id, favoriMi }) => {
  const yanit = await istemci.patch(`/api/kasa/${id}`, { favoriMi });
  return yanit.data;
});

export const sifreSil = createAsyncThunk<string, string>(
  'kasa/sifreSil',
  async (id) => {
    await istemci.delete(`/api/kasa/${id}`);
    return id;
  },
);

const kasaDilimi = createSlice({
  name: 'kasa',
  initialState: baslangic,
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(sifreleriYukle.pending, (state) => {
        state.yukleniyor = true;
        state.hata = undefined;
      })
      .addCase(sifreleriYukle.fulfilled, (state, action) => {
        state.yukleniyor = false;
        state.kayitlar = action.payload;
      })
      .addCase(sifreleriYukle.rejected, (state, action) => {
        state.yukleniyor = false;
        state.hata = action.error.message;
      })
      .addCase(sifreEkle.fulfilled, (state, action) => {
        state.kayitlar.unshift(action.payload);
      })
      .addCase(sifreDuzenle.fulfilled, (state, action) => {
        state.kayitlar = state.kayitlar.map((k) =>
          k.id === action.payload.id ? action.payload : k,
        );
      })
      .addCase(favoriDegistir.fulfilled, (state, action) => {
        state.kayitlar = state.kayitlar.map((k) =>
          k.id === action.payload.id ? action.payload : k,
        );
      })
      .addCase(sifreSil.fulfilled, (state, action) => {
        state.kayitlar = state.kayitlar.filter((k) => k.id !== action.payload);
      });
  },
});

export default kasaDilimi.reducer;
