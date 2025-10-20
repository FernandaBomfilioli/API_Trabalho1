package org.serratec.atividade.controller;

import java.util.List;
import java.util.Optional;

import org.serratec.atividade.entity.Musica;
import org.serratec.atividade.repository.MusicaRepository;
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
@RequestMapping("/musicas")
public class MusicController {

	@Autowired
	private MusicaRepository musicaRepository;
	
	@GetMapping
	public ResponseEntity<List<Musica>> listarUsuarios() {
		List<Musica> musicas = musicaRepository.findAll();
		return ResponseEntity.ok(musicas);
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Musica criarMusica(@Valid @RequestBody Musica musicas) {
		return musicaRepository.save(musicas);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Musica> buscarPorId(@PathVariable Long id) {
		Optional<Musica> musicas = musicaRepository.findById(id);

		if (musicas.isPresent()) {
			return ResponseEntity.ok(musicas.get());
		}

		return ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Musica> atualizar(@PathVariable Long id, @Valid @RequestBody Musica musicas) {
		if (!musicaRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		musicas.setId(id);
		musicas = musicaRepository.save(musicas);

		return ResponseEntity.ok(musicas);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		if (!musicaRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		musicaRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
