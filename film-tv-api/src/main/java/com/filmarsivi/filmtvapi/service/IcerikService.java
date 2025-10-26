package com.filmarsivi.filmtvapi.service;

import com.filmarsivi.filmtvapi.entity.Icerik;
import com.filmarsivi.filmtvapi.repository.IcerikRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IcerikService {

    private final IcerikRepository icerikRepository;

    public IcerikService(IcerikRepository icerikRepository) {
        this.icerikRepository = icerikRepository;
    }

    public Page<Icerik> sayfaliGetir(Pageable pageable) {
        return icerikRepository.findAll(pageable);
    }

    public List<Icerik> tumunuGetir() {
        return icerikRepository.findAll();
    }

    public List<Icerik> favorileriGetir() {
        return icerikRepository.findByFavoriTrue(); // ✅ favori içerikleri getir
    }

    public Optional<Icerik> idIleGetir(Long id) {
        return icerikRepository.findById(id);
    }

    public Icerik kaydet(Icerik icerik) {
        return icerikRepository.save(icerik);
    }

    public Icerik guncelle(Long id, Icerik yeni) {
        return icerikRepository.findById(id)
                .map(eski -> {
                    eski.setBaslik(yeni.getBaslik());
                    eski.setTur(yeni.getTur());
                    eski.setTip(yeni.getTip());
                    eski.setKategori(yeni.getKategori());
                    eski.setImdbPuani(yeni.getImdbPuani());
                    eski.setYayinTarihi(yeni.getYayinTarihi());
                    eski.setAfisUrl(yeni.getAfisUrl());
                    eski.setFavori(yeni.isFavori()); // ✅ favori güncellemesi
                    return icerikRepository.save(eski);
                }).orElseThrow();
    }

    public void sil(Long id) {
        icerikRepository.deleteById(id);
    }
}
