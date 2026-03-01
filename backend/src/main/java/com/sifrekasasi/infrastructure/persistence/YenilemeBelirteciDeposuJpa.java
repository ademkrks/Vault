package com.sifrekasasi.infrastructure.persistence;

import com.sifrekasasi.domain.model.YenilemeBelirteci;
import com.sifrekasasi.domain.repository.YenilemeBelirteciDeposu;
import com.sifrekasasi.infrastructure.persistence.entity.YenilemeBelirteciVarligi;
import com.sifrekasasi.infrastructure.persistence.repository.YenilemeBelirteciJpaDeposu;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public class YenilemeBelirteciDeposuJpa implements YenilemeBelirteciDeposu {
    private final YenilemeBelirteciJpaDeposu jpaDeposu;

    public YenilemeBelirteciDeposuJpa(YenilemeBelirteciJpaDeposu jpaDeposu) {
        this.jpaDeposu = jpaDeposu;
    }

    @Override
    public YenilemeBelirteci kaydet(YenilemeBelirteci belirteci) {
        YenilemeBelirteciVarligi kaydedilen = jpaDeposu.save(varligaDonustur(belirteci));
        belirteci.setId(kaydedilen.getId());
        return belirteci;
    }

    @Override
    public Optional<YenilemeBelirteci> belirteciIleBul(String belirteci) {
        return jpaDeposu.findByBelirteci(belirteci).map(this::modeleDonustur);
    }

    @Override
    public void sil(String belirteci) {
        jpaDeposu.deleteByBelirteci(belirteci);
    }

    @Override
    public void kullaniciBelirtecleriniSil(UUID kullaniciId) {
        jpaDeposu.deleteByKullaniciId(kullaniciId);
    }

    private YenilemeBelirteci modeleDonustur(YenilemeBelirteciVarligi v) {
        return new YenilemeBelirteci(
                v.getId(),
                v.getKullaniciId(),
                v.getBelirteci(),
                v.getSonKullanim(),
                v.getIstemciBilgisi()
        );
    }

    private YenilemeBelirteciVarligi varligaDonustur(YenilemeBelirteci belirteci) {
        YenilemeBelirteciVarligi v = new YenilemeBelirteciVarligi();
        v.setKullaniciId(belirteci.getKullaniciId());
        v.setBelirteci(belirteci.getBelirteci());
        v.setSonKullanim(belirteci.getSonKullanim());
        v.setIstemciBilgisi(belirteci.getIstemciBilgisi());
        return v;
    }
}
