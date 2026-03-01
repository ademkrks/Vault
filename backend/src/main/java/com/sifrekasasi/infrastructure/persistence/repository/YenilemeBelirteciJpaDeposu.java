package com.sifrekasasi.infrastructure.persistence.repository;

import com.sifrekasasi.infrastructure.persistence.entity.YenilemeBelirteciVarligi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

public interface YenilemeBelirteciJpaDeposu extends JpaRepository<YenilemeBelirteciVarligi, UUID> {
    Optional<YenilemeBelirteciVarligi> findByBelirteci(String belirteci);

    @Modifying
    @Transactional
    void deleteByBelirteci(String belirteci);

    @Modifying
    @Transactional
    void deleteByKullaniciId(UUID kullaniciId);
}
