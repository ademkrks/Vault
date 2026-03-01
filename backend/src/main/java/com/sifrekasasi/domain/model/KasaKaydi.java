package com.sifrekasasi.domain.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public class KasaKaydi {
    private UUID id;
    private UUID kullaniciId;
    private String baslik;
    private String kullaniciAdi;
    private String sifreSifreli;
    private String url;
    private String kategori;
    private boolean favoriMi;
    private String notlar;
    private OffsetDateTime olusturmaTarihi;
    private OffsetDateTime guncellemeTarihi;

    public KasaKaydi() {}

    public KasaKaydi(UUID id, UUID kullaniciId, String baslik, String kullaniciAdi, String sifreSifreli,
                     String url, String kategori, boolean favoriMi, String notlar,
                     OffsetDateTime olusturmaTarihi, OffsetDateTime guncellemeTarihi) {
        this.id = id;
        this.kullaniciId = kullaniciId;
        this.baslik = baslik;
        this.kullaniciAdi = kullaniciAdi;
        this.sifreSifreli = sifreSifreli;
        this.url = url;
        this.kategori = kategori;
        this.favoriMi = favoriMi;
        this.notlar = notlar;
        this.olusturmaTarihi = olusturmaTarihi;
        this.guncellemeTarihi = guncellemeTarihi;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getKullaniciId() {
        return kullaniciId;
    }

    public void setKullaniciId(UUID kullaniciId) {
        this.kullaniciId = kullaniciId;
    }

    public String getBaslik() {
        return baslik;
    }

    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public void setKullaniciAdi(String kullaniciAdi) {
        this.kullaniciAdi = kullaniciAdi;
    }

    public String getSifreSifreli() {
        return sifreSifreli;
    }

    public void setSifreSifreli(String sifreSifreli) {
        this.sifreSifreli = sifreSifreli;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public boolean isFavoriMi() {
        return favoriMi;
    }

    public void setFavoriMi(boolean favoriMi) {
        this.favoriMi = favoriMi;
    }

    public String getNotlar() {
        return notlar;
    }

    public void setNotlar(String notlar) {
        this.notlar = notlar;
    }

    public OffsetDateTime getOlusturmaTarihi() {
        return olusturmaTarihi;
    }

    public void setOlusturmaTarihi(OffsetDateTime olusturmaTarihi) {
        this.olusturmaTarihi = olusturmaTarihi;
    }

    public OffsetDateTime getGuncellemeTarihi() {
        return guncellemeTarihi;
    }

    public void setGuncellemeTarihi(OffsetDateTime guncellemeTarihi) {
        this.guncellemeTarihi = guncellemeTarihi;
    }
}
