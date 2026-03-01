import { createAsyncThunk, createSlice } from '@reduxjs/toolkit';
import istemci from '@servisler/istemci';
import { jetonlariKaydet, jetonlariSil } from '@servisler/jetonDeposu';
import { GirisSonucu } from './kimlikTipleri';

interface KimlikDurumu {
  yukleniyor: boolean;
  kullanici?: { adSoyad: string; email: string };
  hata?: string;
}

const baslangic: KimlikDurumu = { yukleniyor: false };

export const pinGirisiYap = createAsyncThunk<
  GirisSonucu,
  { email: string; pin: string }
>('kimlik/pinGirisiYap', async ({ email, pin }) => {
  const yanit = await istemci.post('/api/auth/login', { email, pin });
  await jetonlariKaydet(
    yanit.data.erisimBelirteci,
    yanit.data.yenilemeBelirteci,
  );
  return yanit.data;
});

export const kayitVeGiris = createAsyncThunk<
  GirisSonucu,
  { email: string; adSoyad: string; pin: string }
>('kimlik/kayit', async (body) => {
  const yanit = await istemci.post('/api/auth/register', body);
  await jetonlariKaydet(
    yanit.data.erisimBelirteci,
    yanit.data.yenilemeBelirteci,
  );
  return yanit.data;
});

export const cikisYap = createAsyncThunk('kimlik/cikis', async () => {
  await jetonlariSil();
});

const kimlikDilimi = createSlice({
  name: 'kimlik',
  initialState: baslangic,
  reducers: {},
  extraReducers: (builder) => {
    builder
      .addCase(pinGirisiYap.pending, (state) => {
        state.yukleniyor = true;
        state.hata = undefined;
      })
      .addCase(pinGirisiYap.fulfilled, (state, action) => {
        state.yukleniyor = false;
        state.kullanici = { adSoyad: action.payload.adSoyad, email: '' };
      })
      .addCase(pinGirisiYap.rejected, (state, action) => {
        state.yukleniyor = false;
        state.hata = action.error.message;
      })
      .addCase(kayitVeGiris.pending, (state) => {
        state.yukleniyor = true;
        state.hata = undefined;
      })
      .addCase(kayitVeGiris.fulfilled, (state, action) => {
        state.yukleniyor = false;
        state.kullanici = { adSoyad: action.payload.adSoyad, email: '' };
      })
      .addCase(kayitVeGiris.rejected, (state, action) => {
        state.yukleniyor = false;
        state.hata = action.error.message;
      })
      .addCase(cikisYap.fulfilled, (state) => {
        state.kullanici = undefined;
      });
  },
});

export default kimlikDilimi.reducer;
