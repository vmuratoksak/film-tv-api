package com.filmarsivi.filmtvapi.controller;

import com.filmarsivi.filmtvapi.entity.Kullanici;
import com.filmarsivi.filmtvapi.service.KullaniciService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    private final KullaniciService kullaniciService;

    public AuthController(KullaniciService kullaniciService) {
        this.kullaniciService = kullaniciService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> girisBilgileri) {
        String kullaniciAdi = girisBilgileri.get("kullaniciAdi");
        String sifre = girisBilgileri.get("sifre");

        return kullaniciService.kullaniciAdiIleBul(kullaniciAdi)
                .filter(k -> kullaniciService.sifreDogruMu(sifre, k.getSifre()))
                .map(k -> ResponseEntity.ok(Map.of("mesaj", "Giriş başarılı!")))
                .orElse(ResponseEntity.status(401).body(Map.of("hata", "Kullanıcı adı veya şifre hatalı!")));
    }
}
