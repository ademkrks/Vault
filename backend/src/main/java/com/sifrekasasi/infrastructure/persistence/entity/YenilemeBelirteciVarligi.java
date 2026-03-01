package com.sifrekasasi.infrastructure.persistence.entity;

import jakarta.persistence.*;

import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "yenileme_belirtecleri", indexes = {
        @Index(columnList = "belirteci", unique = true),
        @Index(columnList = "kullanici_id")
})
public class YenilemeBelirteciVarligi {
    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "kullanici_id", nullable = false)
    private UUID kullaniciId;

    @Column(name = "belirteci", nullable = false, length = 1024)
    private String belirteci;

    @Column(name = "son_kullanim", nullable = false)
    private OffsetDateTime sonKullanim;

    @Column(name = "istemci_bilgisi")
    private String istemciBilgisi;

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

    public String getBelirteci() {
        return belirteci;
    }

    public void setBelirteci(String belirteci) {
        this.belirteci = belirteci;
    }

    public OffsetDateTime getSonKullanim() {
        return sonKullanim;
    }

    public void setSonKullanim(OffsetDateTime sonKullanim) {
        this.sonKullanim = sonKullanim;
    }

    public String getIstemciBilgisi() {
        return istemciBilgisi;
    }

    public void setIstemciBilgisi(String istemciBilgisi) {
        this.istemciBilgisi = istemciBilgisi;
    }
}
