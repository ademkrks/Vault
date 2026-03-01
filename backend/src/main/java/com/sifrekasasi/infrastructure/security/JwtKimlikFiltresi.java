package com.sifrekasasi.infrastructure.security;

import com.sifrekasasi.domain.repository.KullaniciDeposu;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import java.util.UUID;

@Component
public class JwtKimlikFiltresi extends OncePerRequestFilter {
    private final JwtTokenServisi jwtTokenServisi;
    private final KullaniciDeposu kullaniciDeposu;

    public JwtKimlikFiltresi(JwtTokenServisi jwtTokenServisi, KullaniciDeposu kullaniciDeposu) {
        this.jwtTokenServisi = jwtTokenServisi;
        this.kullaniciDeposu = kullaniciDeposu;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String header = request.getHeader(HttpHeaders.AUTHORIZATION);
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            if (jwtTokenServisi.belirteciGecerliMi(token)) {
                String kullaniciId = jwtTokenServisi.kullaniciIdAl(token);
                kullaniciDeposu.idIleBul(UUID.fromString(kullaniciId)).ifPresent(k -> {
                    User principal = new User(k.getId().toString(), k.getPinHash(), Collections.emptyList());
                    UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities());
                    auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                    SecurityContextHolder.getContext().setAuthentication(auth);
                });
            }
        }
        filterChain.doFilter(request, response);
    }
}
