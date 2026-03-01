package com.sifrekasasi.infrastructure.encryption;

import com.sifrekasasi.domain.service.SifrelemeServisi;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class AesSifrelemeServisi implements SifrelemeServisi {
    private static final String ALGORITMA = "AES/GCM/NoPadding";
    private static final int IV_BOYUTU = 12;
    private static final int TAG_BIT = 128;
    private final SecureRandom random = new SecureRandom();

    private final String gizliAnahtar;
    private SecretKeySpec keySpec;

    public AesSifrelemeServisi(@Value("${encryption.aes-key}") String gizliAnahtar) {
        this.gizliAnahtar = gizliAnahtar;
    }

    @PostConstruct
    public void hazirla() {
        byte[] keyBytes;
        if (gizliAnahtar.length() == 32) {
            keyBytes = gizliAnahtar.getBytes(StandardCharsets.UTF_8);
        } else {
            keyBytes = Base64.getDecoder().decode(gizliAnahtar);
        }
        if (keyBytes.length != 32) {
            throw new IllegalStateException("AES-256 anahtarı 32 byte olmalı");
        }
        this.keySpec = new SecretKeySpec(keyBytes, "AES");
    }

    @Override
    public String sifreyiSifrele(String acikSifre) {
        try {
            byte[] iv = new byte[IV_BOYUTU];
            random.nextBytes(iv);
            Cipher cipher = Cipher.getInstance(ALGORITMA);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec, new GCMParameterSpec(TAG_BIT, iv));
            byte[] sifreli = cipher.doFinal(acikSifre.getBytes(StandardCharsets.UTF_8));

            ByteBuffer buffer = ByteBuffer.allocate(iv.length + sifreli.length);
            buffer.put(iv);
            buffer.put(sifreli);
            return Base64.getEncoder().encodeToString(buffer.array());
        } catch (Exception e) {
            throw new IllegalStateException("Şifreleme hatası", e);
        }
    }

    @Override
    public String sifreyiCoz(String sifreliDeger) {
        try {
            byte[] veri = Base64.getDecoder().decode(sifreliDeger);
            ByteBuffer buffer = ByteBuffer.wrap(veri);
            byte[] iv = new byte[IV_BOYUTU];
            buffer.get(iv);
            byte[] sifreli = new byte[buffer.remaining()];
            buffer.get(sifreli);

            Cipher cipher = Cipher.getInstance(ALGORITMA);
            cipher.init(Cipher.DECRYPT_MODE, keySpec, new GCMParameterSpec(TAG_BIT, iv));
            return new String(cipher.doFinal(sifreli), StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new IllegalStateException("Şifre çözme hatası", e);
        }
    }
}
