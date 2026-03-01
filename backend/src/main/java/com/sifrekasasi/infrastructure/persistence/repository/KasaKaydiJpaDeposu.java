package com.sifrekasasi.infrastructure.persistence.repository;

import com.sifrekasasi.infrastructure.persistence.entity.KasaKaydiVarligi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface KasaKaydiJpaDeposu extends JpaRepository<KasaKaydiVarligi, UUID> {
    List<KasaKaydiVarligi> findAllByKullaniciId(UUID kullaniciId);

    @Query("select k from KasaKaydiVarligi k where k.kullaniciId=:kullaniciId and (" +
            "lower(k.baslik) like lower(concat('%', :ifade, '%')) or " +
            "lower(k.kullaniciAdi) like lower(concat('%', :ifade, '%')) or " +
            "lower(k.kategori) like lower(concat('%', :ifade, '%')) )")
    List<KasaKaydiVarligi> ara(@Param("kullaniciId") UUID kullaniciId, @Param("ifade") String ifade);
}
