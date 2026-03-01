package com.sifrekasasi.domain.model;

import java.time.OffsetDateTime;
import java.util.UUID;

public class YenilemeBelirteci {
    private UUID id;
    private UUID kullaniciId;
    private String belirteci;
    private OffsetDateTime sonKullanim;
    private String istemciBilgisi;

    public YenilemeBelirteci() {}

    public YenilemeBelirteci(UUID id, UUID kullaniciId, String belirteci,
                             OffsetDateTime sonKullanim, String istemciBilgisi) {
        this.id = id;
        this.kullaniciId = kullaniciId;
        this.belirteci = belirteci;
        this.sonKullanim = sonKullanim;
        this.istemciBilgisi = istemciBilgisi;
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
