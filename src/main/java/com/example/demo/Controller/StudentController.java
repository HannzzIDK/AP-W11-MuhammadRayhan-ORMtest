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

import com.example.demo.Model.Student;
import com.example.demo.Repo.studentRepo;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private studentRepo studentRepo;

    @GetMapping
    public Iterable<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    @PostMapping
    public String addStudent(
            @RequestParam String nama, @RequestParam String nim,
            @RequestParam String kelas,
            @RequestParam int killcount, @RequestParam int assist, @RequestParam int death) {
        Student n = new Student(null, nama, nim, kelas, killcount, assist, death);
        studentRepo.save(n);
        return "Saved Student";
    }

    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable Integer id,
            @RequestParam String nama, @RequestParam String nim, @RequestParam String kelas,
            @RequestParam int killcount, @RequestParam int assist, @RequestParam int death) {
        return studentRepo.findById(id).map(studentLama -> {
            studentLama.setNama(nama);
            studentLama.setNim(nim);
            studentLama.setKelas(kelas);
            studentLama.setKillcount(killcount);
            studentLama.setAssist(assist);
            studentLama.setDeath(death);
            studentRepo.save(studentLama);
            return "Data Student dengan ID " + id + " berhasil diupdate!";
        }).orElse("Gagal: Data dengan ID " + id + " tidak ditemukan.");
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        if (studentRepo.existsById(id)) {
            studentRepo.deleteById(id);
            return "Data Student dengan ID " + id + " berhasil dihapus!";
        } else {
            return "Gagal: Data dengan ID " + id + " tidak ditemukan.";
        }
    }
}