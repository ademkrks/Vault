package com.sifrekasasi.application.usecase;

import com.sifrekasasi.application.dto.SifreGuncelleDto;
import com.sifrekasasi.domain.model.KasaKaydi;
import com.sifrekasasi.domain.repository.KasaKaydiDeposu;
import com.sifrekasasi.domain.service.SifrelemeServisi;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.UUID;

@Component
public class SifreGuncelleUseCase {
    private final KasaKaydiDeposu kasaKaydiDeposu;
    private final SifrelemeServisi sifrelemeServisi;

    public SifreGuncelleUseCase(KasaKaydiDeposu kasaKaydiDeposu, SifrelemeServisi sifrelemeServisi) {
        this.kasaKaydiDeposu = kasaKaydiDeposu;
        this.sifrelemeServisi = sifrelemeServisi;
    }

    public KasaKaydi sifreyiGuncelle(UUID kullaniciId, UUID kayitId, SifreGuncelleDto dto) {
        KasaKaydi mevcut = kasaKaydiDeposu.idIleBul(kayitId)
                .filter(k -> k.getKullaniciId().equals(kullaniciId))
                .orElseThrow(() -> new IllegalArgumentException("Kayıt bulunamadı"));

        if (dto.getBaslik() != null) mevcut.setBaslik(dto.getBaslik());
        if (dto.getKullaniciAdi() != null) mevcut.setKullaniciAdi(dto.getKullaniciAdi());
        if (dto.getSifre() != null) mevcut.setSifreSifreli(sifrelemeServisi.sifreyiSifrele(dto.getSifre()));
        if (dto.getUrl() != null) mevcut.setUrl(dto.getUrl());
        if (dto.getKategori() != null) mevcut.setKategori(dto.getKategori());
        if (dto.getFavoriMi() != null) mevcut.setFavoriMi(dto.getFavoriMi());
        if (dto.getNotlar() != null) mevcut.setNotlar(dto.getNotlar());

        mevcut.setGuncellemeTarihi(OffsetDateTime.now());
        return kasaKaydiDeposu.kaydet(mevcut);
    }
}
