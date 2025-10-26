package com.filmarsivi.filmtvapi.repository;

import com.filmarsivi.filmtvapi.entity.Icerik;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IcerikRepository extends JpaRepository<Icerik, Long> {

    List<Icerik> findByFavoriTrue(); // ✅ Favori içerikleri getir
}
