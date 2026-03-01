import { configureStore } from '@reduxjs/toolkit';
import kimlikReducer from '@ozellikler/kimlikDogrulama/kimlikDilimi';
import kasaReducer from '@ozellikler/kasa/kasaDilimi';
import ayarReducer from '@ozellikler/ayarlar/ayarDilimi';

export const store = configureStore({
  reducer: {
    kimlik: kimlikReducer,
    kasa: kasaReducer,
    ayarlar: ayarReducer,
  },
});

export type KokDurum = ReturnType<typeof store.getState>;
export type MagazaDispatch = typeof store.dispatch;
