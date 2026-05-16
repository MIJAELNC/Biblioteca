package com.example.demo.Controller;
import com.example.demo.Model.Autor;
import com.example.demo.Service.*;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/autores")
public class autorController {
	
	private final autorService autorService;

   
    public autorController(autorService autorService) {
        this.autorService = autorService;
    }

    // REGISTRAR AUTORES
    @PostMapping
    public ResponseEntity<Autor> registrarAutor(@RequestBody Autor autor) {
        Autor nuevoAutor = autorService.registrarAutor(autor);
        return ResponseEntity.ok(nuevoAutor);
    }

    // LISTAR AUTORES
    @GetMapping
    public ResponseEntity<List<Autor>> listarAutores() {
        return ResponseEntity.ok(autorService.listarAutores());
    }

}
