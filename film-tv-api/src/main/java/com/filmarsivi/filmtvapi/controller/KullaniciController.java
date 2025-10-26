package com.filmarsivi.filmtvapi.controller;

import com.filmarsivi.filmtvapi.entity.Kullanici;
import com.filmarsivi.filmtvapi.service.KullaniciService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/kullanici")
public class KullaniciController {

    private final KullaniciService kullaniciService;

    public KullaniciController(KullaniciService kullaniciService) {
        this.kullaniciService = kullaniciService;
    }

    @PostMapping("/kayit")
    public ResponseEntity<Kullanici> kayitOl(@RequestBody Kullanici kullanici) {
        Kullanici kaydedilen = kullaniciService.kayitOl(kullanici);
        return ResponseEntity.ok(kaydedilen);
    }
}
