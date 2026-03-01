package com.sifrekasasi.domain.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public class Kullanici {
    private UUID id;
    private String email;
    private String adSoyad;
    private String pinHash;
    private boolean kilitliMi;
    private OffsetDateTime kilitAcilmaZamani;
    private int hataliGirisSayisi;
    private OffsetDateTime olusturmaTarihi;
    private OffsetDateTime guncellemeTarihi;

    public Kullanici() {
    }

    public Kullanici(UUID id, String email, String adSoyad, String pinHash, boolean kilitliMi,
                     OffsetDateTime kilitAcilmaZamani, int hataliGirisSayisi,
                     OffsetDateTime olusturmaTarihi, OffsetDateTime guncellemeTarihi) {
        this.id = id;
        this.email = email;
        this.adSoyad = adSoyad;
        this.pinHash = pinHash;
        this.kilitliMi = kilitliMi;
        this.kilitAcilmaZamani = kilitAcilmaZamani;
        this.hataliGirisSayisi = hataliGirisSayisi;
        this.olusturmaTarihi = olusturmaTarihi;
        this.guncellemeTarihi = guncellemeTarihi;
    }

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
