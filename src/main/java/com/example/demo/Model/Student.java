package com.example.demo.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orangnya")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nama;
    private String nim;
    private String kelas;
    private Integer killcount;
    private Integer assist;
    private Integer death;

    public Student() {
    }

    public Student(Integer id, String nama, String nim, String kelas, Integer killcount, Integer assist,
            Integer death) {
        this.id = id;
        this.nama = nama;
        this.nim = nim;
        this.kelas = kelas;
        this.killcount = killcount;
        this.assist = assist;
        this.death = death;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getKelas() {
        return kelas;
    }

    public void setKelas(String kelas) {
        this.kelas = kelas;
    }

    public Integer getKillcount() {
        return killcount;
    }

    public void setKillcount(Integer killcount) {
        this.killcount = killcount;
    }

    public Integer getAssist() {
        return assist;
    }

    public void setAssist(Integer assist) {
        this.assist = assist;
    }

    public Integer getDeath() {
        return death;
    }

    public void setDeath(Integer death) {
        this.death = death;
    }
}