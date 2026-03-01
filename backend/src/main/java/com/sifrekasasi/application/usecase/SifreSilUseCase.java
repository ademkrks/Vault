package com.sifrekasasi.application.usecase;

import com.sifrekasasi.domain.repository.KasaKaydiDeposu;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class SifreSilUseCase {
    private final KasaKaydiDeposu kasaKaydiDeposu;

    public SifreSilUseCase(KasaKaydiDeposu kasaKaydiDeposu) {
        this.kasaKaydiDeposu = kasaKaydiDeposu;
    }

    public void sifreyiSil(UUID kullaniciId, UUID kayitId) {
        kasaKaydiDeposu.idIleBul(kayitId)
                .filter(k -> k.getKullaniciId().equals(kullaniciId))
                .orElseThrow(() -> new IllegalArgumentException("Kayıt bulunamadı"));
        kasaKaydiDeposu.sil(kayitId);
    }
}
