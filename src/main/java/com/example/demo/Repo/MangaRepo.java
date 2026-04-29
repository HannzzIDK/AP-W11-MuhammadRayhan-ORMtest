package com.example.demo.Repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.Manga;

@Repository
public interface MangaRepo extends CrudRepository<Manga, Integer> {

}
