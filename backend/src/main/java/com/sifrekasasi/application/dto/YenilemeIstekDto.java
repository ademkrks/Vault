package com.sifrekasasi.application.dto;

import jakarta.validation.constraints.NotBlank;

public class YenilemeIstekDto {
    @NotBlank
    private String yenilemeBelirteci;

    public String getYenilemeBelirteci() {
        return yenilemeBelirteci;
    }

    public void setYenilemeBelirteci(String yenilemeBelirteci) {
        this.yenilemeBelirteci = yenilemeBelirteci;
    }
}
