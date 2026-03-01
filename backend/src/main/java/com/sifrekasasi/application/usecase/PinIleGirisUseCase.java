package com.sifrekasasi.application.usecase;

import com.sifrekasasi.application.dto.GirisIstekDto;
import com.sifrekasasi.application.dto.GirisYanitiDto;
import com.sifrekasasi.domain.model.Kullanici;
import com.sifrekasasi.domain.model.YenilemeBelirteci;
import com.sifrekasasi.domain.repository.KullaniciDeposu;
import com.sifrekasasi.domain.repository.YenilemeBelirteciDeposu;
import com.sifrekasasi.domain.service.JwtServisi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
public class PinIleGirisUseCase {
    private final KullaniciDeposu kullaniciDeposu;
    private final YenilemeBelirteciDeposu yenilemeBelirteciDeposu;
    private final PasswordEncoder passwordEncoder;
    private final JwtServisi jwtServisi;
    private final int maksimumHata;
    private final int kilitSuresiDakika;

    public PinIleGirisUseCase(KullaniciDeposu kullaniciDeposu,
                              YenilemeBelirteciDeposu yenilemeBelirteciDeposu,
                              PasswordEncoder passwordEncoder,
                              JwtServisi jwtServisi,
                              @Value("${guvenlik.maksimum-hata}") int maksimumHata,
                              @Value("${guvenlik.kilit-suresi-dk}") int kilitSuresiDakika) {
        this.kullaniciDeposu = kullaniciDeposu;
        this.yenilemeBelirteciDeposu = yenilemeBelirteciDeposu;
        this.passwordEncoder = passwordEncoder;
        this.jwtServisi = jwtServisi;
        this.maksimumHata = maksimumHata;
        this.kilitSuresiDakika = kilitSuresiDakika;
    }

    public GirisYanitiDto pinIleGirisYap(GirisIstekDto dto, String istemciBilgisi) {
        Kullanici kullanici = kullaniciDeposu.emailIleBul(dto.getEmail().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Kullanıcı bulunamadı"));

        if (kullanici.isKilitliMi() && kullanici.getKilitAcilmaZamani() != null
                && kullanici.getKilitAcilmaZamani().isAfter(OffsetDateTime.now())) {
            throw new IllegalStateException("Hesap geçici olarak kilitli");
        }

        if (!passwordEncoder.matches(dto.getPin(), kullanici.getPinHash())) {
            kullanici.setHataliGirisSayisi(kullanici.getHataliGirisSayisi() + 1);
            if (kullanici.getHataliGirisSayisi() >= maksimumHata) {
                kullanici.setKilitliMi(true);
                kullanici.setKilitAcilmaZamani(OffsetDateTime.now().plusMinutes(kilitSuresiDakika));
            }
            kullaniciDeposu.kaydet(kullanici);
            throw new IllegalArgumentException("PIN hatalı");
        }

        kullanici.setHataliGirisSayisi(0);
        kullanici.setKilitliMi(false);
        kullanici.setKilitAcilmaZamani(null);
        kullaniciDeposu.kaydet(kullanici);

        String erisimToken = jwtServisi.erisimBelirteciUret(kullanici);
        String yenilemeToken = jwtServisi.yenilemeBelirteciUret(kullanici, istemciBilgisi);

        YenilemeBelirteci yenilemeBelirteci = new YenilemeBelirteci(
                null,
                kullanici.getId(),
                yenilemeToken,
                OffsetDateTime.now().plusDays(30),
                istemciBilgisi
        );
        yenilemeBelirteciDeposu.kaydet(yenilemeBelirteci);

        return new GirisYanitiDto(erisimToken, yenilemeToken, kullanici.getAdSoyad());
    }
}
