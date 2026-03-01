import * as Keychain from 'react-native-keychain';

const ERISIM = 'kasa_erisim';
const YENILEME = 'kasa_yenileme';

export const jetonlariKaydet = async (erisim: string, yenileme: string) => {
  await Keychain.setGenericPassword(ERISIM, erisim, { service: ERISIM });
  await Keychain.setGenericPassword(YENILEME, yenileme, { service: YENILEME });
};

export const erisimJetonuAl = async () => {
  const kayit = await Keychain.getGenericPassword({ service: ERISIM });
  return kayit ? kayit.password : null;
};

export const yenilemeJetonuAl = async () => {
  const kayit = await Keychain.getGenericPassword({ service: YENILEME });
  return kayit ? kayit.password : null;
};

export const jetonlariSil = async () => {
  await Keychain.resetGenericPassword({ service: ERISIM });
  await Keychain.resetGenericPassword({ service: YENILEME });
};
