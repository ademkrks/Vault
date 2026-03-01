package com.sifrekasasi.application.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public class SifreYanitiDto {
    private UUID id;
    private String baslik;
    private String kullaniciAdi;
    private String sifre;
    private String url;
    private String kategori;
    private boolean favoriMi;
    private String notlar;
    private OffsetDateTime guncellemeTarihi;

    public SifreYanitiDto(UUID id, String baslik, String kullaniciAdi, String sifre, String url,
                          String kategori, boolean favoriMi, String notlar, OffsetDateTime guncellemeTarihi) {
        this.id = id;
        this.baslik = baslik;
        this.kullaniciAdi = kullaniciAdi;
        this.sifre = sifre;
        this.url = url;
        this.kategori = kategori;
        this.favoriMi = favoriMi;
        this.notlar = notlar;
        this.guncellemeTarihi = guncellemeTarihi;
    }

    public UUID getId() {
        return id;
    }

    public String getBaslik() {
        return baslik;
    }

    public String getKullaniciAdi() {
        return kullaniciAdi;
    }

    public String getSifre() {
        return sifre;
    }

    public String getUrl() {
        return url;
    }

    public String getKategori() {
        return kategori;
    }

    public boolean isFavoriMi() {
        return favoriMi;
    }

    public String getNotlar() {
        return notlar;
    }

    public OffsetDateTime getGuncellemeTarihi() {
        return guncellemeTarihi;
    }
}
