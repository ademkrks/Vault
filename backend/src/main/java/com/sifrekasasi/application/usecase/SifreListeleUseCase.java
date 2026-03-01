package com.sifrekasasi.application.usecase;

import com.sifrekasasi.application.dto.SifreYanitiDto;
import com.sifrekasasi.domain.model.KasaKaydi;
import com.sifrekasasi.domain.repository.KasaKaydiDeposu;
import com.sifrekasasi.domain.service.SifrelemeServisi;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class SifreListeleUseCase {
    private final KasaKaydiDeposu kasaKaydiDeposu;
    private final SifrelemeServisi sifrelemeServisi;

    public SifreListeleUseCase(KasaKaydiDeposu kasaKaydiDeposu, SifrelemeServisi sifrelemeServisi) {
        this.kasaKaydiDeposu = kasaKaydiDeposu;
        this.sifrelemeServisi = sifrelemeServisi;
    }

    public List<SifreYanitiDto> sifreListesiniGetir(UUID kullaniciId, String arama) {
        List<KasaKaydi> kayitlar = arama == null || arama.isBlank()
                ? kasaKaydiDeposu.kullaniciKayitlariniListele(kullaniciId)
                : kasaKaydiDeposu.kullaniciKayitlariniAra(kullaniciId, arama);

        return kayitlar.stream()
                .map(k -> new SifreYanitiDto(
                        k.getId(),
                        k.getBaslik(),
                        k.getKullaniciAdi(),
                        sifrelemeServisi.sifreyiCoz(k.getSifreSifreli()),
                        k.getUrl(),
                        k.getKategori(),
                        k.isFavoriMi(),
                        k.getNotlar(),
                        k.getGuncellemeTarihi()))
                .collect(Collectors.toList());
    }
}
