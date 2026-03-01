package com.sifrekasasi.infrastructure.persistence;

import com.sifrekasasi.domain.model.Kullanici;
import com.sifrekasasi.domain.repository.KullaniciDeposu;
import com.sifrekasasi.infrastructure.persistence.entity.KullaniciVarligi;
import com.sifrekasasi.infrastructure.persistence.repository.KullaniciJpaDeposu;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class KullaniciDeposuJpa implements KullaniciDeposu {
    private final KullaniciJpaDeposu jpaDeposu;

    public KullaniciDeposuJpa(KullaniciJpaDeposu jpaDeposu) {
        this.jpaDeposu = jpaDeposu;
    }

    @Override
    public Kullanici kaydet(Kullanici kullanici) {
        KullaniciVarligi varlik = varligaDonustur(kullanici);
        return modeleDonustur(jpaDeposu.save(varlik));
    }

    @Override
    public Optional<Kullanici> emailIleBul(String email) {
        return jpaDeposu.findByEmail(email).map(this::modeleDonustur);
    }

    @Override
    public Optional<Kullanici> idIleBul(UUID id) {
        return jpaDeposu.findById(id).map(this::modeleDonustur);
    }

    @Override
    public void sil(UUID id) {
        jpaDeposu.deleteById(id);
    }

    private KullaniciVarligi varligaDonustur(Kullanici k) {
        KullaniciVarligi v = new KullaniciVarligi();
        v.setId(k.getId());
        v.setEmail(k.getEmail());
        v.setAdSoyad(k.getAdSoyad());
        v.setPinHash(k.getPinHash());
        v.setKilitliMi(k.isKilitliMi());
        v.setKilitAcilmaZamani(k.getKilitAcilmaZamani());
        v.setHataliGirisSayisi(k.getHataliGirisSayisi());
        v.setOlusturmaTarihi(k.getOlusturmaTarihi());
        v.setGuncellemeTarihi(k.getGuncellemeTarihi());
        return v;
    }

    private Kullanici modeleDonustur(KullaniciVarligi v) {
        return new Kullanici(
                v.getId(),
                v.getEmail(),
                v.getAdSoyad(),
                v.getPinHash(),
                v.isKilitliMi(),
                v.getKilitAcilmaZamani(),
                v.getHataliGirisSayisi(),
                v.getOlusturmaTarihi(),
                v.getGuncellemeTarihi()
        );
    }
}
