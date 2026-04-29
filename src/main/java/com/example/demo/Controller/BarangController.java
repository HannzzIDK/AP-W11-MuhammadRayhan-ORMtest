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

import com.example.demo.Model.barangDiKelas;
import com.example.demo.Repo.barangDiKelasRepo;

@RestController
@RequestMapping("/api/barang")
public class BarangController {

    @Autowired
    private barangDiKelasRepo barangRepo;

    @GetMapping
    public Iterable<barangDiKelas> getAllBarang() {
        return barangRepo.findAll();
    }

    @PostMapping
    public String addBarang(@RequestParam String nama_barang, @RequestParam String jenis, @RequestParam Integer jumlah,
            @RequestParam Integer harga, @RequestParam Integer total_harga, @RequestParam String kelas) {
        barangDiKelas n = new barangDiKelas(null, nama_barang, jenis, jumlah, harga, total_harga, kelas);
        barangRepo.save(n);
        return "Saved barang";
    }

    @PutMapping("/{id}")
    public String updateBarang(
            @PathVariable Integer id,
            @RequestParam String nama_barang, @RequestParam String jenis, @RequestParam Integer jumlah,
            @RequestParam Integer harga, @RequestParam Integer total_harga, @RequestParam String kelas) {
        return barangRepo.findById(id).map(barangLama -> {
            barangLama.setNamaBarang(nama_barang);
            barangLama.setJenisBarang(jenis);
            barangLama.setJumlah(jumlah);
            barangLama.setHarga(harga);
            barangLama.setTotalHarga(total_harga);
            barangLama.setKelas(kelas);
            barangRepo.save(barangLama);
            return "Data barang dengan ID " + id + " berhasil diupdate!";
        }).orElse("Gagal: Data dengan ID " + id + " tidak ditemukan.");
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        if (barangRepo.existsById(id)) {
            barangRepo.deleteById(id);
            return "Data manga dengan ID " + id + " berhasil dihapus!";
        } else {
            return "Gagal: Data dengan ID " + id + " tidak ditemukan.";
        }
    }
}