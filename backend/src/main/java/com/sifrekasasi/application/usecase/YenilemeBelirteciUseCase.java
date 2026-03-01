package com.sifrekasasi.application.usecase;

import com.sifrekasasi.application.dto.GirisYanitiDto;
import com.sifrekasasi.domain.model.Kullanici;
import com.sifrekasasi.domain.model.YenilemeBelirteci;
import com.sifrekasasi.domain.repository.KullaniciDeposu;
import com.sifrekasasi.domain.repository.YenilemeBelirteciDeposu;
import com.sifrekasasi.domain.service.JwtServisi;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class YenilemeBelirteciUseCase {
    private final YenilemeBelirteciDeposu yenilemeBelirteciDeposu;
    private final KullaniciDeposu kullaniciDeposu;
    private final JwtServisi jwtServisi;

    public YenilemeBelirteciUseCase(YenilemeBelirteciDeposu yenilemeBelirteciDeposu,
                                    KullaniciDeposu kullaniciDeposu,
                                    JwtServisi jwtServisi) {
        this.yenilemeBelirteciDeposu = yenilemeBelirteciDeposu;
        this.kullaniciDeposu = kullaniciDeposu;
        this.jwtServisi = jwtServisi;
    }

    public GirisYanitiDto yenilemeBelirteciIleYenile(String token, String istemciBilgisi) {
        YenilemeBelirteci kayit = yenilemeBelirteciDeposu.belirteciIleBul(token)
                .orElseThrow(() -> new IllegalArgumentException("Yenileme belirteci geçersiz"));

        if (kayit.getSonKullanim().isBefore(OffsetDateTime.now())) {
            yenilemeBelirteciDeposu.sil(token);
            throw new IllegalStateException("Yenileme belirteci süresi doldu");
        }

        Kullanici kullanici = kullaniciDeposu.idIleBul(kayit.getKullaniciId())
                .orElseThrow(() -> new IllegalStateException("Kullanıcı bulunamadı"));

        String erisimToken = jwtServisi.erisimBelirteciUret(kullanici);
        String yeniYenileme = jwtServisi.yenilemeBelirteciUret(kullanici, istemciBilgisi);

        yenilemeBelirteciDeposu.sil(token);
        yenilemeBelirteciDeposu.kaydet(new YenilemeBelirteci(null, kullanici.getId(), yeniYenileme,
                OffsetDateTime.now().plusDays(30), istemciBilgisi));

        return new GirisYanitiDto(erisimToken, yeniYenileme, kullanici.getAdSoyad());
    }
}
