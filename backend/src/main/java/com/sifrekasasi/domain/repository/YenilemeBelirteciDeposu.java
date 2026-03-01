package com.sifrekasasi.domain.repository;

import com.sifrekasasi.domain.model.YenilemeBelirteci;

import java.util.Optional;
import java.util.UUID;

public interface YenilemeBelirteciDeposu {
    YenilemeBelirteci kaydet(YenilemeBelirteci belirteci);
    Optional<YenilemeBelirteci> belirteciIleBul(String belirteci);
    void sil(String belirteci);
    void kullaniciBelirtecleriniSil(UUID kullaniciId);
}
