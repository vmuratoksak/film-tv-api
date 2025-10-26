package com.filmarsivi.filmtvapi.controller;

import com.filmarsivi.filmtvapi.entity.Icerik;
import com.filmarsivi.filmtvapi.service.IcerikService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/icerikler")
public class IcerikController {

    private final IcerikService icerikService;

    public IcerikController(IcerikService icerikService) {
        this.icerikService = icerikService;
    }

    @GetMapping("/sayfali")
    public Page<Icerik> sayfaliGetir(Pageable pageable) {
        return icerikService.sayfaliGetir(pageable);
    }

    @GetMapping
    public List<Icerik> tumunuGetir() {
        return icerikService.tumunuGetir();
    }

    @GetMapping("/favoriler") // ✅ favori içerikler
    public List<Icerik> favoriOlanlariGetir() {
        return icerikService.favorileriGetir();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Icerik> idIleGetir(@PathVariable Long id) {
        return icerikService.idIleGetir(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Icerik yeniKaydet(@RequestBody Icerik icerik) {
        return icerikService.kaydet(icerik);
    }

    @PutMapping("/{id}")
    public Icerik guncelle(@PathVariable Long id, @RequestBody Icerik icerik) {
        return icerikService.guncelle(id, icerik);
    }

    @DeleteMapping("/{id}")
    public void sil(@PathVariable Long id) {
        icerikService.sil(id);
    }

    @GetMapping(value = "/export/csv", produces = "text/csv")
    public ResponseEntity<String> csvExport() {
        List<Icerik> icerikler = icerikService.tumunuGetir();

        String csv = "ID,Başlık,Tür,Tip,Kategori,IMDB,YayınTarihi,Favori\n" +
                icerikler.stream()
                        .map(i -> String.format("%d,%s,%s,%s,%s,%.1f,%s,%s",
                                i.getId(),
                                i.getBaslik(),
                                i.getTur(),
                                i.getTip(),
                                i.getKategori(),
                                i.getImdbPuani(),
                                i.getYayinTarihi() != null ? i.getYayinTarihi().toString() : "",
                                i.isFavori() ? "EVET" : "HAYIR"))
                        .collect(Collectors.joining("\n"));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=icerikler.csv")
                .contentType(new MediaType("text", "csv", StandardCharsets.UTF_8))
                .body(csv);
    }

    @GetMapping(value = "/export/json", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Icerik>> jsonExport() {
        return ResponseEntity.ok(icerikService.tumunuGetir());
    }
}
