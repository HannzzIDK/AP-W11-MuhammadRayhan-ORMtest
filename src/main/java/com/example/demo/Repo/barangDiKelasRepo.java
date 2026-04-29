package com.example.demo.Repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Model.barangDiKelas;

@Repository
public interface barangDiKelasRepo extends CrudRepository<barangDiKelas, Integer> {

}
