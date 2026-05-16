package com.example.demo.Service;
import java.util.List;

import org.springframework.stereotype.Service;
import com.example.demo.Model.Autor;
import com.example.demo.Repository.AutorRepository;



@Service
public class autorService {
	
	private final AutorRepository autorRepository;
	
	public autorService (AutorRepository autorRepository) {
		this.autorRepository = autorRepository;
	}
	
	public Autor registrarAutor (Autor autor) {
		if(autor.getNombre() == null || autor.getNombre().trim().isEmpty()) {
			throw new IllegalArgumentException("Por favor ingrese un nombre");
		}
		if(autor.getNacionalidad() == null || autor.getNacionalidad().trim().isEmpty()) {
			throw new IllegalArgumentException("Por favor ingrese su nacionalidad");
		}
		
		return autorRepository.save(autor);
	}
	
	public List<Autor> listarAutores(){
		    return autorRepository.findAll();
	}
	
	public Autor buscarPorId(Integer id) {
        return autorRepository.findById(id).orElseThrow(() -> new RuntimeException("No hay el ID del autor" + id));
    }
	
}
