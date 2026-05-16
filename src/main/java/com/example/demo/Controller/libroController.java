package com.example.demo.Controller;
import com.example.demo.Service.*;
import com.example.demo.Model.*;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/libro")
public class libroController {
	
	private final libroService libroService;

    
    public libroController(libroService libroService) {
        this.libroService = libroService;
    }

    //REGISTRAMOS LIBROS
    @PostMapping
    public ResponseEntity<Libro> registrarLibro(@RequestBody Libro libro, @RequestParam Integer idAutor) {
        Libro nuevoLibro = libroService.registrarLibro(libro, idAutor);
        return ResponseEntity.ok(nuevoLibro);
    }

    //MOSTRAR LOS LIBROS
    @GetMapping
    public ResponseEntity<List<Libro>> listarLibros() {
        return ResponseEntity.ok(libroService.listarLibros());
    }

    //BUSCAR LIBRO
    @GetMapping("/{id}")
    public ResponseEntity<Libro> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(libroService.buscarPorId(id));
    }

    // ELIMINAR LIBRO
    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarLibro(@PathVariable Integer id) {
        libroService.eliminarLibro(id);
        return ResponseEntity.ok("Libro con ID " + id + " fue eliminado correctamente.");
    }

}
