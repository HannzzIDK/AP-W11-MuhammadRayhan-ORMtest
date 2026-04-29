package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sawit")
public class Sawit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Double tinggi_batang;
    private Double umur_pohon;
    private Double harga_buah;

    public Sawit() {
    }

    public Sawit(Integer id, Double tinggi_batang, Double umur_pohon, Double harga_buah) {
        this.id = id;
        this.tinggi_batang = tinggi_batang;
        this.umur_pohon = umur_pohon;
        this.harga_buah = harga_buah;
    }

    // getters and setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getTinggiBatang() {
        return tinggi_batang;
    }

    public void setTinggiBatang(Double tinggiBatang) {
        this.tinggi_batang = tinggiBatang;
    }

    public Double getUmurPohon() {
        return umur_pohon;
    }

    public void setUmurPohon(Double umurPohon) {
        this.umur_pohon = umurPohon;
    }

    public Double getHargaBuah() {
        return harga_buah;
    }

    public void setHargaBuah(Double harga_buah) {
        this.harga_buah = harga_buah;
    }
}
