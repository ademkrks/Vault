package com.sifrekasasi.application.usecase;

import com.sifrekasasi.application.dto.KayitIstekDto;
import com.sifrekasasi.domain.model.Kullanici;
import com.sifrekasasi.domain.repository.KullaniciDeposu;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.Optional;
import java.util.UUID;

@Component
public class KullaniciKayitUseCase {
    private final KullaniciDeposu kullaniciDeposu;
    private final PasswordEncoder passwordEncoder;

    public KullaniciKayitUseCase(KullaniciDeposu kullaniciDeposu, PasswordEncoder passwordEncoder) {
        this.kullaniciDeposu = kullaniciDeposu;
        this.passwordEncoder = passwordEncoder;
    }

    public Kullanici kullaniciKayitEt(KayitIstekDto dto) {
        Optional<Kullanici> mevcut = kullaniciDeposu.emailIleBul(dto.getEmail());
        if (mevcut.isPresent()) {
            throw new IllegalArgumentException("Email zaten kayıtlı");
        }
        OffsetDateTime simdi = OffsetDateTime.now();
        Kullanici kullanici = new Kullanici(
                UUID.randomUUID(),
                dto.getEmail().toLowerCase(),
                dto.getAdSoyad(),
                passwordEncoder.encode(dto.getPin()),
                false,
                null,
                0,
                simdi,
                simdi
        );
        return kullaniciDeposu.kaydet(kullanici);
    }
}
