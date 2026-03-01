package com.sifrekasasi.infrastructure.persistence.repository;

import com.sifrekasasi.infrastructure.persistence.entity.KullaniciVarligi;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface KullaniciJpaDeposu extends JpaRepository<KullaniciVarligi, UUID> {
    Optional<KullaniciVarligi> findByEmail(String email);
}
