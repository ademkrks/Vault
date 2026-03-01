package com.sifrekasasi.presentation.controller;

import com.sifrekasasi.application.dto.SifreGuncelleDto;
import com.sifrekasasi.application.dto.SifreKaydetDto;
import com.sifrekasasi.application.dto.SifreYanitiDto;
import com.sifrekasasi.application.usecase.*;
import com.sifrekasasi.domain.model.KasaKaydi;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/kasa")
public class KasaController {
    private final SifreListeleUseCase sifreListeleUseCase;
    private final SifreEkleUseCase sifreEkleUseCase;
    private final SifreGuncelleUseCase sifreGuncelleUseCase;
    private final SifreSilUseCase sifreSilUseCase;
    private final TumVeriyiSilUseCase tumVeriyiSilUseCase;

    public KasaController(SifreListeleUseCase sifreListeleUseCase,
                          SifreEkleUseCase sifreEkleUseCase,
                          SifreGuncelleUseCase sifreGuncelleUseCase,
                          SifreSilUseCase sifreSilUseCase,
                          TumVeriyiSilUseCase tumVeriyiSilUseCase) {
        this.sifreListeleUseCase = sifreListeleUseCase;
        this.sifreEkleUseCase = sifreEkleUseCase;
        this.sifreGuncelleUseCase = sifreGuncelleUseCase;
        this.sifreSilUseCase = sifreSilUseCase;
        this.tumVeriyiSilUseCase = tumVeriyiSilUseCase;
    }

    @GetMapping
    public ResponseEntity<List<SifreYanitiDto>> sifreleriListele(@RequestParam(value = "q", required = false) String arama,
                                                                 Authentication authentication) {
        UUID kullaniciId = kullaniciIdAl(authentication);
        return ResponseEntity.ok(sifreListeleUseCase.sifreListesiniGetir(kullaniciId, arama));
    }

    @PostMapping
    public ResponseEntity<SifreYanitiDto> sifreEkle(@Valid @RequestBody SifreKaydetDto dto, Authentication authentication) {
        UUID kullaniciId = kullaniciIdAl(authentication);
        KasaKaydi kayit = sifreEkleUseCase.yeniSifreKaydet(kullaniciId, dto);
        SifreYanitiDto yanit = new SifreYanitiDto(kayit.getId(), kayit.getBaslik(), kayit.getKullaniciAdi(),
                dto.getSifre(), kayit.getUrl(), kayit.getKategori(), kayit.isFavoriMi(), kayit.getNotlar(), kayit.getGuncellemeTarihi());
        return ResponseEntity.ok(yanit);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<SifreYanitiDto> sifreGuncelle(@PathVariable("id") UUID id,
                                                        @RequestBody SifreGuncelleDto dto,
                                                        Authentication authentication) {
        UUID kullaniciId = kullaniciIdAl(authentication);
        KasaKaydi kayit = sifreGuncelleUseCase.sifreyiGuncelle(kullaniciId, id, dto);
        SifreYanitiDto yanit = new SifreYanitiDto(kayit.getId(), kayit.getBaslik(), kayit.getKullaniciAdi(),
                dto.getSifre() != null ? dto.getSifre() : "********", kayit.getUrl(), kayit.getKategori(),
                kayit.isFavoriMi(), kayit.getNotlar(), kayit.getGuncellemeTarihi());
        return ResponseEntity.ok(yanit);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> sifreSil(@PathVariable("id") UUID id, Authentication authentication) {
        sifreSilUseCase.sifreyiSil(kullaniciIdAl(authentication), id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/hepsi")
    public ResponseEntity<Void> tumVerileriSil(Authentication authentication) {
        tumVeriyiSilUseCase.tumVerileriSil(kullaniciIdAl(authentication));
        return ResponseEntity.noContent().build();
    }

    private UUID kullaniciIdAl(Authentication authentication) {
        User user = (User) authentication.getPrincipal();
        return UUID.fromString(user.getUsername());
    }
}
