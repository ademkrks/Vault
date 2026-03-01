package com.sifrekasasi.presentation.controller;

import com.sifrekasasi.application.dto.SifreUretYanitiDto;
import com.sifrekasasi.application.usecase.SifreUretUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/yardimci")
public class YardimciController {
    private final SifreUretUseCase sifreUretUseCase;

    public YardimciController(SifreUretUseCase sifreUretUseCase) {
        this.sifreUretUseCase = sifreUretUseCase;
    }

    @GetMapping("/sifre-uret")
    public ResponseEntity<SifreUretYanitiDto> sifreUret() {
        return ResponseEntity.ok(sifreUretUseCase.gucluSifreUret());
    }
}
