package com.sifrekasasi.application.usecase;

import com.sifrekasasi.application.dto.SifreKaydetDto;
import com.sifrekasasi.domain.model.KasaKaydi;
import com.sifrekasasi.domain.repository.KasaKaydiDeposu;
import com.sifrekasasi.domain.service.SifrelemeServisi;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.UUID;

@Component
public class SifreEkleUseCase {
    private final KasaKaydiDeposu kasaKaydiDeposu;
    private final SifrelemeServisi sifrelemeServisi;

    public SifreEkleUseCase(KasaKaydiDeposu kasaKaydiDeposu, SifrelemeServisi sifrelemeServisi) {
        this.kasaKaydiDeposu = kasaKaydiDeposu;
        this.sifrelemeServisi = sifrelemeServisi;
    }

    public KasaKaydi yeniSifreKaydet(UUID kullaniciId, SifreKaydetDto dto) {
        OffsetDateTime simdi = OffsetDateTime.now();
        KasaKaydi kayit = new KasaKaydi(
                UUID.randomUUID(),
                kullaniciId,
                dto.getBaslik(),
                dto.getKullaniciAdi(),
                sifrelemeServisi.sifreyiSifrele(dto.getSifre()),
                dto.getUrl(),
                dto.getKategori(),
                dto.isFavoriMi(),
                dto.getNotlar(),
                simdi,
                simdi
        );
        return kasaKaydiDeposu.kaydet(kayit);
    }
}
