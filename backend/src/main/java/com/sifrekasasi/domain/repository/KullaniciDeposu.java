package com.sifrekasasi.domain.repository;

import com.sifrekasasi.domain.model.Kullanici;

import java.util.Optional;
import java.util.UUID;

public interface KullaniciDeposu {
    Kullanici kaydet(Kullanici kullanici);
    Optional<Kullanici> emailIleBul(String email);
    Optional<Kullanici> idIleBul(UUID id);
    void sil(UUID id);
}
