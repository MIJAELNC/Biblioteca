package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.yaml.snakeyaml.events.Event.ID;

import com.example.demo.Model.Autor;

public interface AutorRepository extends JpaRepository<Autor, Integer> {

}
