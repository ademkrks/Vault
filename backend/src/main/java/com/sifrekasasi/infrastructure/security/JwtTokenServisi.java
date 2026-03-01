package com.sifrekasasi.infrastructure.security;

import com.sifrekasasi.domain.model.Kullanici;
import com.sifrekasasi.domain.service.JwtServisi;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.UUID;

@Component
public class JwtTokenServisi implements JwtServisi {
    private final SecretKey anahtar;
    private final long erisimDakika;
    private final long yenilemeDakika;

    public JwtTokenServisi(@Value("${jwt.gizli}") String gizli,
                           @Value("${jwt.erisim-suresi-dk}") long erisimDakika,
                           @Value("${jwt.yenileme-suresi-dk}") long yenilemeDakika) {
        this.anahtar = Keys.hmacShaKeyFor(gizli.getBytes(StandardCharsets.UTF_8));
        this.erisimDakika = erisimDakika;
        this.yenilemeDakika = yenilemeDakika;
    }

    @Override
    public String erisimBelirteciUret(Kullanici kullanici) {
        Instant simdi = Instant.now();
        return Jwts.builder()
                .setSubject(kullanici.getId().toString())
                .setIssuedAt(Date.from(simdi))
                .setExpiration(Date.from(simdi.plus(erisimDakika, ChronoUnit.MINUTES)))
                .signWith(anahtar, SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public String yenilemeBelirteciUret(Kullanici kullanici, String istemciBilgisi) {
        Instant simdi = Instant.now();
        return Jwts.builder()
                .setSubject(kullanici.getId().toString())
                .claim("cihaz", istemciBilgisi)
                .setIssuedAt(Date.from(simdi))
                .setExpiration(Date.from(simdi.plus(yenilemeDakika, ChronoUnit.MINUTES)))
                .signWith(anahtar, SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public boolean belirteciGecerliMi(String token) {
        try {
            Claims claims = Jwts.parserBuilder().setSigningKey(anahtar).build().parseClaimsJws(token).getBody();
            return claims.getExpiration().after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String kullaniciIdAl(String token) {
        Claims claims = Jwts.parserBuilder().setSigningKey(anahtar).build().parseClaimsJws(token).getBody();
        return claims.getSubject();
    }
}
