package com.sifrekasasi.application.dto;

public class GirisYanitiDto {
    private String erisimBelirteci;
    private String yenilemeBelirteci;
    private String adSoyad;

    public GirisYanitiDto(String erisimBelirteci, String yenilemeBelirteci, String adSoyad) {
        this.erisimBelirteci = erisimBelirteci;
        this.yenilemeBelirteci = yenilemeBelirteci;
        this.adSoyad = adSoyad;
    }

    public String getErisimBelirteci() {
        return erisimBelirteci;
    }

    public String getYenilemeBelirteci() {
        return yenilemeBelirteci;
    }

    public String getAdSoyad() {
        return adSoyad;
    }
}
