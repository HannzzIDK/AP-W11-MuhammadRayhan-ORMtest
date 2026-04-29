package com.example.demo.Repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.Game;

@Repository
public interface GameRepo extends CrudRepository<Game, Integer> {

}
