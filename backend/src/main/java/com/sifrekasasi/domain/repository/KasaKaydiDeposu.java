package com.sifrekasasi.domain.repository;

import com.sifrekasasi.domain.model.KasaKaydi;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface KasaKaydiDeposu {
    KasaKaydi kaydet(KasaKaydi kayit);
    List<KasaKaydi> kullaniciKayitlariniListele(UUID kullaniciId);
    Optional<KasaKaydi> idIleBul(UUID id);
    void sil(UUID id);
    List<KasaKaydi> kullaniciKayitlariniAra(UUID kullaniciId, String ifade);
}
