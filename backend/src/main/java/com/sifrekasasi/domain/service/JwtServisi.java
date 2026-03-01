package com.sifrekasasi.domain.service;

import com.sifrekasasi.domain.model.Kullanici;

public interface JwtServisi {
    String erisimBelirteciUret(Kullanici kullanici);
    String yenilemeBelirteciUret(Kullanici kullanici, String istemciBilgisi);
    boolean belirteciGecerliMi(String token);
    String kullaniciIdAl(String token);
}
