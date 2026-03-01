package com.sifrekasasi.application.dto;

import jakarta.validation.constraints.NotBlank;

public class SifreKaydetDto {
    @NotBlank
    private String baslik;
    private String kullaniciAdi;
    @NotBlank
    private String sifre;
    private String url;
    private String kategori;
    private boolean favoriMi;
    private String notlar;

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

    public String getSifre() {
        return sifre;
    }

    public void setSifre(String sifre) {
        this.sifre = sifre;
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
}
