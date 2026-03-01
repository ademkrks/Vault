CREATE TABLE IF NOT EXISTS kullanicilar (
    id UUID PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    ad_soyad VARCHAR(255) NOT NULL,
    pin_hash VARCHAR(255) NOT NULL,
    kilitli_mi BOOLEAN NOT NULL DEFAULT FALSE,
    kilit_acilma_zamani TIMESTAMP WITH TIME ZONE,
    hatali_giris_sayisi INT NOT NULL DEFAULT 0,
    olusturma_tarihi TIMESTAMP WITH TIME ZONE NOT NULL,
    guncelleme_tarihi TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE IF NOT EXISTS kasa_kayitlari (
    id UUID PRIMARY KEY,
    kullanici_id UUID NOT NULL REFERENCES kullanicilar(id) ON DELETE CASCADE,
    baslik VARCHAR(255) NOT NULL,
    kullanici_adi VARCHAR(255),
    sifre_sifreli TEXT NOT NULL,
    url VARCHAR(255),
    kategori VARCHAR(100),
    favori_mi BOOLEAN NOT NULL DEFAULT FALSE,
    notlar TEXT,
    olusturma_tarihi TIMESTAMP WITH TIME ZONE NOT NULL,
    guncelleme_tarihi TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE IF NOT EXISTS yenileme_belirtecleri (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    kullanici_id UUID NOT NULL REFERENCES kullanicilar(id) ON DELETE CASCADE,
    belirteci TEXT UNIQUE NOT NULL,
    son_kullanim TIMESTAMP WITH TIME ZONE NOT NULL,
    istemci_bilgisi VARCHAR(255)
);
