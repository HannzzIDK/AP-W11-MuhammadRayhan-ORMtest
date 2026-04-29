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

import com.example.demo.Model.Game;
import com.example.demo.Repo.GameRepo;

@RestController
@RequestMapping("/api/game")
public class GameController {

    @Autowired
    private GameRepo gameRepo;

    @GetMapping
    public Iterable<Game> getAllGame() {
        return gameRepo.findAll();
    }

    @PostMapping
    public String addGame(@RequestParam Integer id, @RequestParam String title, @RequestParam String genre,
            @RequestParam String developer, @RequestParam String publisher, @RequestParam Integer year,
            @RequestParam Double price) {
        Game n = new Game(null, title, genre, developer, publisher, year, price);
        gameRepo.save(n);
        return "Saved game";
    }

    @PutMapping("/{id}")
    public String updateGame(
            @PathVariable Integer id,
            @RequestParam String title, @RequestParam String genre, @RequestParam String developer,
            @RequestParam String publisher, @RequestParam Integer year, @RequestParam Double price) {
        return gameRepo.findById(id).map(gameLama -> {
            gameLama.setTitle(title);
            gameLama.setGenre(genre);
            gameLama.setDeveloper(developer);
            gameLama.setPublisher(publisher);
            gameLama.setYear(year);
            gameLama.setPrice(price);
            gameRepo.save(gameLama);
            return "Data Game dengan ID " + id + " berhasil diupdate!";
        }).orElse("Gagal: Data dengan ID " + id + " tidak ditemukan.");
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Integer id) {
        if (gameRepo.existsById(id)) {
            gameRepo.deleteById(id);
            return "Data manga dengan ID " + id + " berhasil dihapus!";
        } else {
            return "Gagal: Data dengan ID " + id + " tidak ditemukan.";
        }
    }
}