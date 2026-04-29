package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Model.Manga;
import com.example.demo.Repo.MangaRepo;

@RestController
@RequestMapping("/api/manga")
public class MangaController {

    @Autowired
    private MangaRepo mangaRepo;

    @GetMapping
    public Iterable<Manga> getAllManga() {
        return mangaRepo.findAll();
    }

    @PostMapping
    public String addManga(
            @RequestParam String judul, @RequestParam String pengarang, @RequestParam String penerbit,
            @RequestParam Integer tahunTerbit, @RequestParam Integer jumlahVolume, @RequestParam Integer harga) {
        Manga n = new Manga(null, judul, pengarang, penerbit, tahunTerbit, jumlahVolume, harga);
        mangaRepo.save(n);
        return "Saved manga";
    }

    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable Integer id,
            @RequestParam String judul, @RequestParam String pengarang, @RequestParam String penerbit,
            @RequestParam Integer tahunTerbit, @RequestParam Integer jumlahVolume, @RequestParam Integer harga) {
        return mangaRepo.findById(id).map(mangaLama -> {
            mangaLama.setJudul(judul);
            mangaLama.setPengarang(pengarang);
            mangaLama.setPenerbit(penerbit);
            mangaLama.setTahunTerbit(tahunTerbit);
            mangaLama.setJumlahVolume(jumlahVolume);
            mangaLama.setHarga(harga);
            mangaRepo.save(mangaLama);
            return "Data Manga dengan ID " + id + " berhasil diupdate!";
        }).orElse("Gagal: Data dengan ID " + id + " tidak ditemukan.");
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        if (mangaRepo.existsById(id)) {
            mangaRepo.deleteById(id);
            return "Data manga dengan ID " + id + " berhasil dihapus!";
        } else {
            return "Gagal: Data dengan ID " + id + " tidak ditemukan.";
        }
    }
}