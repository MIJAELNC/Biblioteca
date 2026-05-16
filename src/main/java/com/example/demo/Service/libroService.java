package com.example.demo.Service;
import java.time.Year;
import java.util.List;

import org.springframework.stereotype.Service;
import com.example.demo.Model.Autor;
import com.example.demo.Model.Libro;
import com.example.demo.Repository.AutorRepository;
import com.example.demo.Repository.LibroRepository;

@Service
public class libroService {
	
	private final LibroRepository libroRepository ;
	private final AutorRepository autorRepository;
	
	public libroService (LibroRepository libroRepository ,AutorRepository autorRespository) {
		this.libroRepository =  libroRepository;
		this.autorRepository = autorRespository;
	}
	
	public Libro registrarLibro (Libro libro , Integer idAutor) {
		
		Autor autor = autorRepository.findById(idAutor)
                .orElseThrow(() -> new RuntimeException("Autor no encontrado con el ID: " + idAutor));
		
		if(libro.getTitulo() == null || libro.getTitulo().trim().isEmpty()) {
			throw new IllegalArgumentException("Por favor ingrese un titulo para el libro");
		}
		if(libro.getEditorial() == null || libro.getEditorial().trim().isEmpty()) {
			throw new IllegalArgumentException("Por favor ingrese su editorial del libro");
		}
		int anioActual = Year.now().getValue(); 
        if (libro.getAnioPublicacion() == null || libro.getAnioPublicacion() > anioActual) {
            throw new IllegalArgumentException("El año de publicación no puede ser mayor al año actual(" + anioActual + ").");
        }
        
        libro.setAutor(autor);
        
        return libroRepository.save(libro);
		
	}
	
	public List<Libro> listarLibros() {
        return libroRepository.findAll();
    }
	
	public Libro buscarPorId(Integer id) {
        return libroRepository.findById(id).orElseThrow(() -> new RuntimeException("Libro no encontrado con el ID: " + id));
    }

    public void eliminarLibro(Integer id) {
        if (!libroRepository.existsById(id)) {
            throw new RuntimeException("El libro con ID " + id + " no existe.");
        }
        libroRepository.deleteById(id);
    }
	
}
