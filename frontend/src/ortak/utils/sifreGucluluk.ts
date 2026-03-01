export const sifreGuclulukHesapla = (sifre: string): number => {
  let puan = 0;
  if (sifre.length >= 12) {
    puan += 2;
  }
  if (/[A-Z]/.test(sifre)) {
    puan += 2;
  }
  if (/[a-z]/.test(sifre)) {
    puan += 2;
  }
  if (/[0-9]/.test(sifre)) {
    puan += 2;
  }
  if (/[^A-Za-z0-9]/.test(sifre)) {
    puan += 2;
  }
  return Math.min(puan, 10);
};
