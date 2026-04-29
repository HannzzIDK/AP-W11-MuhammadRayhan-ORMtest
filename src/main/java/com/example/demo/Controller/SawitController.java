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

import com.example.demo.Model.Sawit;
import com.example.demo.Repo.sawitRepo;

@RestController
@RequestMapping("/api/sawit")
public class SawitController {

    @Autowired
    private sawitRepo sawitRepo;

    @GetMapping
    public Iterable<Sawit> getAllSawit() {
        return sawitRepo.findAll();
    }

    @PostMapping
    public String addStudent(
            @RequestParam Double tinggi_batang, @RequestParam Double umur_pohon, @RequestParam Double harga_buah) {
        Sawit n = new Sawit(null, tinggi_batang, umur_pohon, harga_buah);
        sawitRepo.save(n);
        return "Saved sawit";
    }

    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable Integer id,
            @RequestParam Double tinggi_batang, @RequestParam Double umur_pohon, @RequestParam Double harga_buah) {
        return sawitRepo.findById(id).map(sawitLama -> {
            sawitLama.setTinggiBatang(tinggi_batang);
            sawitLama.setUmurPohon(umur_pohon);
            sawitLama.setHargaBuah(harga_buah);
            sawitRepo.save(sawitLama);
            return "Data Sawit dengan ID " + id + " berhasil diupdate!";
        }).orElse("Gagal: Data dengan ID " + id + " tidak ditemukan.");
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        if (sawitRepo.existsById(id)) {
            sawitRepo.deleteById(id);
            return "Data Sawit dengan ID " + id + " berhasil dihapus!";
        } else {
            return "Gagal: Data dengan ID " + id + " tidak ditemukan.";
        }
    }
}