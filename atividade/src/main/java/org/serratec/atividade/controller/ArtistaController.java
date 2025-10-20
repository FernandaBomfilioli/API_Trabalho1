package org.serratec.atividade.controller;

import java.util.List;
import java.util.Optional;

import org.serratec.atividade.entity.Artista;
import org.serratec.atividade.repository.ArtistaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/artistas")
public class ArtistaController {

	@Autowired
	private ArtistaRepository artistaRepository;
	
	@GetMapping
	public ResponseEntity<List<Artista>> listarUsuarios() {
		List<Artista> artistas = artistaRepository.findAll();
		return ResponseEntity.ok(artistas);
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Artista criarArtista(@Valid @RequestBody Artista artista) {
		return artistaRepository.save(artista);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Artista> buscarPorId(@PathVariable Long id) {
		Optional<Artista> artista = artistaRepository.findById(id);

		if (artista.isPresent()) {
			return ResponseEntity.ok(artista.get());
		}

		return ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Artista> atualizar(@PathVariable Long id, @Valid @RequestBody Artista artista) {
		if (!artistaRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		artista.setId(id);
		artista = artistaRepository.save(artista);

		return ResponseEntity.ok(artista);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		if (!artistaRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		artistaRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
