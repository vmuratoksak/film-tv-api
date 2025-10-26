package com.filmarsivi.filmtvapi.service;

import com.filmarsivi.filmtvapi.entity.Kullanici;
import com.filmarsivi.filmtvapi.repository.KullaniciRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class KullaniciService {

    private final KullaniciRepository kullaniciRepository;
    private final PasswordEncoder passwordEncoder;

    public KullaniciService(KullaniciRepository kullaniciRepository, PasswordEncoder passwordEncoder) {
        this.kullaniciRepository = kullaniciRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Kullanici kayitOl(Kullanici kullanici) {
        kullanici.setSifre(passwordEncoder.encode(kullanici.getSifre()));
        return kullaniciRepository.save(kullanici);
    }

    public Optional<Kullanici> kullaniciAdiIleBul(String kullaniciAdi) {
        return kullaniciRepository.findByKullaniciAdi(kullaniciAdi);
    }
    public boolean sifreDogruMu(String girilenSifre, String hashlenmisSifre) {
        return passwordEncoder.matches(girilenSifre, hashlenmisSifre);
    }

}
