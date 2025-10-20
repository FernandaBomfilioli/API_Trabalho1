package org.serratec.atividade.controller;

import java.util.List;
import java.util.Optional;

import org.serratec.atividade.entity.Playlist;
import org.serratec.atividade.repository.PlaylistRepository;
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
@RequestMapping("/playlist")
public class PlaylistController {
	@Autowired
	private PlaylistRepository playlistRepository;
	
	@GetMapping
	public ResponseEntity<List<Playlist>> listarUsuarios() {
		List<Playlist> playlist = playlistRepository.findAll();
		return ResponseEntity.ok(playlist);
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Playlist criarPlaylist(@Valid @RequestBody Playlist playlist) {
		return playlistRepository.save(playlist);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Playlist> buscarPorId(@PathVariable Long id) {
		Optional<Playlist> playlist = playlistRepository.findById(id);

		if (playlist.isPresent()) {
			return ResponseEntity.ok(playlist.get());
		}

		return ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Playlist> atualizar(@PathVariable Long id, @Valid @RequestBody Playlist playlist) {
		if (!playlistRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		playlist.setId(id);
		playlist = playlistRepository.save(playlist);

		return ResponseEntity.ok(playlist);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		if (!playlistRepository.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		playlistRepository.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
