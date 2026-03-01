package com.sifrekasasi.infrastructure.security;

import com.sifrekasasi.domain.repository.KullaniciDeposu;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class KimlikDogrulamaServisi implements UserDetailsService {
    private final KullaniciDeposu kullaniciDeposu;

    public KimlikDogrulamaServisi(KullaniciDeposu kullaniciDeposu) {
        this.kullaniciDeposu = kullaniciDeposu;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return kullaniciDeposu.emailIleBul(username.toLowerCase())
                .map(k -> User.withUsername(k.getEmail()).password(k.getPinHash()).authorities("USER").build())
                .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı bulunamadı"));
    }
}
