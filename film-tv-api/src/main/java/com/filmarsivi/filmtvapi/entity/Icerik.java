package com.filmarsivi.filmtvapi.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Icerik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String baslik;
    private String tur;       // Örn: Aksiyon, Komedi
    private String tip;       // film / dizi
    private String kategori;  // Örn: Oscar Ödüllü, Popüler, Tavsiye
    private double imdbPuani;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate yayinTarihi;

    private String afisUrl;   // ✅ Afiş (poster) URL'si

    private boolean favori = false;  // ✅ Favori içerik işareti
}
