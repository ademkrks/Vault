package com.sifrekasasi.presentation.controller;

import com.sifrekasasi.application.dto.*;
import com.sifrekasasi.application.usecase.KullaniciKayitUseCase;
import com.sifrekasasi.application.usecase.PinIleGirisUseCase;
import com.sifrekasasi.application.usecase.YenilemeBelirteciUseCase;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/auth")
public class KimlikDogrulamaController {
    private final KullaniciKayitUseCase kullaniciKayitUseCase;
    private final PinIleGirisUseCase pinIleGirisUseCase;
    private final YenilemeBelirteciUseCase yenilemeBelirteciUseCase;

    public KimlikDogrulamaController(KullaniciKayitUseCase kullaniciKayitUseCase,
                                     PinIleGirisUseCase pinIleGirisUseCase,
                                     YenilemeBelirteciUseCase yenilemeBelirteciUseCase) {
        this.kullaniciKayitUseCase = kullaniciKayitUseCase;
        this.pinIleGirisUseCase = pinIleGirisUseCase;
        this.yenilemeBelirteciUseCase = yenilemeBelirteciUseCase;
    }

    @PostMapping("/register")
    public ResponseEntity<GirisYanitiDto> kayitOl(@Valid @RequestBody KayitIstekDto dto, HttpServletRequest request) {
        kullaniciKayitUseCase.kullaniciKayitEt(dto);
        GirisYanitiDto yanit = pinIleGirisUseCase.pinIleGirisYap(
                new GirisIstekDto(){{
                    setEmail(dto.getEmail());
                    setPin(dto.getPin());
                }}, istemciBilgisi(request));
        return ResponseEntity.ok(yanit);
    }

    @PostMapping("/login")
    public ResponseEntity<GirisYanitiDto> girisYap(@Valid @RequestBody GirisIstekDto dto, HttpServletRequest request) {
        return ResponseEntity.ok(pinIleGirisUseCase.pinIleGirisYap(dto, istemciBilgisi(request)));
    }

    @PostMapping("/refresh")
    public ResponseEntity<GirisYanitiDto> yenile(@Valid @RequestBody YenilemeIstekDto dto, HttpServletRequest request) {
        return ResponseEntity.ok(yenilemeBelirteciUseCase.yenilemeBelirteciIleYenile(dto.getYenilemeBelirteci(), istemciBilgisi(request)));
    }

    private String istemciBilgisi(HttpServletRequest request) {
        String agent = request.getHeader("User-Agent");
        String ip = request.getRemoteAddr();
        return agent + "|" + ip;
    }
}
