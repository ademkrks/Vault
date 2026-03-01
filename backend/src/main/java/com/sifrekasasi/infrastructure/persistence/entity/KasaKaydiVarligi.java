package com.sifrekasasi.infrastructure.persistence.entity;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "kasa_kayitlari", indexes = {
        @Index(columnList = "kullanici_id"),
        @Index(columnList = "baslik")
})
public class KasaKaydiVarligi {
    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "kullanici_id", nullable = false)
    private UUID kullaniciId;

    @Column(name = "baslik", nullable = false)
    private String baslik;

    @Column(name = "kullanici_adi")
    private String kullaniciAdi;

    @Column(name = "sifre_sifreli", nullable = false, length = 2048)
    private String sifreSifreli;

    @Column(name = "url")
    private String url;

    @Column(name = "kategori")
    private String kategori;

    @Column(name = "favori_mi", nullable = false)
    private boolean favoriMi;

    @Column(name = "notlar", length = 2048)
    private String notlar;

    @Column(name = "olusturma_tarihi", nullable = false)
    private OffsetDateTime olusturmaTarihi;

    @Column(name = "guncelleme_tarihi", nullable = false)
    private OffsetDateTime guncellemeTarihi;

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
