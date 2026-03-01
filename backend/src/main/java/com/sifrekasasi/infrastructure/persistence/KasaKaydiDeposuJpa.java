package com.sifrekasasi.infrastructure.persistence;

import com.sifrekasasi.domain.model.KasaKaydi;
import com.sifrekasasi.domain.repository.KasaKaydiDeposu;
import com.sifrekasasi.infrastructure.persistence.entity.KasaKaydiVarligi;
import com.sifrekasasi.infrastructure.persistence.repository.KasaKaydiJpaDeposu;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
public class KasaKaydiDeposuJpa implements KasaKaydiDeposu {
    private final KasaKaydiJpaDeposu jpaDeposu;

    public KasaKaydiDeposuJpa(KasaKaydiJpaDeposu jpaDeposu) {
        this.jpaDeposu = jpaDeposu;
    }

    @Override
    public KasaKaydi kaydet(KasaKaydi kayit) {
        return modeleDonustur(jpaDeposu.save(varligaDonustur(kayit)));
    }

    @Override
    public List<KasaKaydi> kullaniciKayitlariniListele(UUID kullaniciId) {
        return jpaDeposu.findAllByKullaniciId(kullaniciId).stream()
                .map(this::modeleDonustur)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<KasaKaydi> idIleBul(UUID id) {
        return jpaDeposu.findById(id).map(this::modeleDonustur);
    }

    @Override
    public void sil(UUID id) {
        jpaDeposu.deleteById(id);
    }

    @Override
    public List<KasaKaydi> kullaniciKayitlariniAra(UUID kullaniciId, String ifade) {
        return jpaDeposu.ara(kullaniciId, ifade).stream()
                .map(this::modeleDonustur)
                .collect(Collectors.toList());
    }

    private KasaKaydiVarligi varligaDonustur(KasaKaydi k) {
        KasaKaydiVarligi v = new KasaKaydiVarligi();
        v.setId(k.getId());
        v.setKullaniciId(k.getKullaniciId());
        v.setBaslik(k.getBaslik());
        v.setKullaniciAdi(k.getKullaniciAdi());
        v.setSifreSifreli(k.getSifreSifreli());
        v.setUrl(k.getUrl());
        v.setKategori(k.getKategori());
        v.setFavoriMi(k.isFavoriMi());
        v.setNotlar(k.getNotlar());
        v.setOlusturmaTarihi(k.getOlusturmaTarihi());
        v.setGuncellemeTarihi(k.getGuncellemeTarihi());
        return v;
    }

    private KasaKaydi modeleDonustur(KasaKaydiVarligi v) {
        return new KasaKaydi(
                v.getId(),
                v.getKullaniciId(),
                v.getBaslik(),
                v.getKullaniciAdi(),
                v.getSifreSifreli(),
                v.getUrl(),
                v.getKategori(),
                v.isFavoriMi(),
                v.getNotlar(),
                v.getOlusturmaTarihi(),
                v.getGuncellemeTarihi()
        );
    }
}
