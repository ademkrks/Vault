package com.sifrekasasi.application.usecase;

import com.sifrekasasi.application.dto.SifreUretYanitiDto;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class SifreUretUseCase {
    private static final String KARAKTERLER = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_=+";
    private final SecureRandom random = new SecureRandom();

    public SifreUretYanitiDto gucluSifreUret() {
        int uzunluk = 18;
        StringBuilder sb = new StringBuilder(uzunluk);
        for (int i = 0; i < uzunluk; i++) {
            sb.append(KARAKTERLER.charAt(random.nextInt(KARAKTERLER.length())));
        }
        return new SifreUretYanitiDto(sb.toString());
    }
}
