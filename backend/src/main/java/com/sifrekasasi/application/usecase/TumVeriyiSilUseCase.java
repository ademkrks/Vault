package com.sifrekasasi.application.usecase;

import com.sifrekasasi.domain.repository.KasaKaydiDeposu;
import com.sifrekasasi.domain.repository.YenilemeBelirteciDeposu;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TumVeriyiSilUseCase {
    private final KasaKaydiDeposu kasaKaydiDeposu;
    private final YenilemeBelirteciDeposu yenilemeBelirteciDeposu;

    public TumVeriyiSilUseCase(KasaKaydiDeposu kasaKaydiDeposu, YenilemeBelirteciDeposu yenilemeBelirteciDeposu) {
        this.kasaKaydiDeposu = kasaKaydiDeposu;
        this.yenilemeBelirteciDeposu = yenilemeBelirteciDeposu;
    }

    public void tumVerileriSil(UUID kullaniciId) {
        kasaKaydiDeposu.kullaniciKayitlariniListele(kullaniciId)
                .forEach(k -> kasaKaydiDeposu.sil(k.getId()));
        yenilemeBelirteciDeposu.kullaniciBelirtecleriniSil(kullaniciId);
    }
}
