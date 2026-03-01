import axios, { AxiosHeaders, InternalAxiosRequestConfig } from 'axios';
import Config from 'react-native-config';
import {
  erisimJetonuAl,
  yenilemeJetonuAl,
  jetonlariKaydet,
  jetonlariSil,
} from './jetonDeposu';

const API_URL = Config.API_URL || 'http://localhost:8080';

const istemci = axios.create({
  baseURL: API_URL,
  timeout: 8000,
});

istemci.interceptors.request.use(async (config: InternalAxiosRequestConfig) => {
  const token = await erisimJetonuAl();
  if (token) {
    const headers = AxiosHeaders.from(config.headers);
    headers.set('Authorization', `Bearer ${token}`);
    config.headers = headers;
  }
  return config;
});

istemci.interceptors.response.use(
  (yanit) => yanit,
  async (hata) => {
    const orijinal = hata.config as
      | (InternalAxiosRequestConfig & { _tekrar?: boolean })
      | undefined;
    if (hata.response?.status === 401 && orijinal && !orijinal._tekrar) {
      orijinal._tekrar = true;
      const yenileme = await yenilemeJetonuAl();
      if (yenileme) {
        try {
          const r = await axios.post(`${API_URL}/api/auth/refresh`, {
            yenilemeBelirteci: yenileme,
          });
          await jetonlariKaydet(
            r.data.erisimBelirteci,
            r.data.yenilemeBelirteci,
          );
          const headers = AxiosHeaders.from(orijinal.headers);
          headers.set('Authorization', `Bearer ${r.data.erisimBelirteci}`);
          orijinal.headers = headers;
          return istemci(orijinal);
        } catch {
          await jetonlariSil();
        }
      }
    }
    return Promise.reject(hata);
  },
);

export default istemci;
