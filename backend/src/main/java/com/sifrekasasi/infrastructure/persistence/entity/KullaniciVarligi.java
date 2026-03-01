package com.sifrekasasi.infrastructure.persistence.entity;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "kullanicilar")
public class KullaniciVarligi {
    @Id
    @Column(name = "id")
    private UUID id;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "ad_soyad", nullable = false)
    private String adSoyad;

    @Column(name = "pin_hash", nullable = false)
    private String pinHash;

    @Column(name = "kilitli_mi", nullable = false)
    private boolean kilitliMi;

    @Column(name = "kilit_acilma_zamani")
    private OffsetDateTime kilitAcilmaZamani;

    @Column(name = "hatali_giris_sayisi", nullable = false)
    private int hataliGirisSayisi;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public void setAdSoyad(String adSoyad) {
        this.adSoyad = adSoyad;
    }

    public String getPinHash() {
        return pinHash;
    }

    public void setPinHash(String pinHash) {
        this.pinHash = pinHash;
    }

    public boolean isKilitliMi() {
        return kilitliMi;
    }

    public void setKilitliMi(boolean kilitliMi) {
        this.kilitliMi = kilitliMi;
    }

    public OffsetDateTime getKilitAcilmaZamani() {
        return kilitAcilmaZamani;
    }

    public void setKilitAcilmaZamani(OffsetDateTime kilitAcilmaZamani) {
        this.kilitAcilmaZamani = kilitAcilmaZamani;
    }

    public int getHataliGirisSayisi() {
        return hataliGirisSayisi;
    }

    public void setHataliGirisSayisi(int hataliGirisSayisi) {
        this.hataliGirisSayisi = hataliGirisSayisi;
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
