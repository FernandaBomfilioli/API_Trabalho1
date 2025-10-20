package org.serratec.atividade.controller;

import java.util.List;
import java.util.Optional;

import org.serratec.atividade.entity.Usuario;
import org.serratec.atividade.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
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
@RequestMapping("/usuarios")
public class UsuarioController {
	@Autowired
	private UsuarioRepository userRep;
	
	@GetMapping
	public ResponseEntity<List<Usuario>> listarUsuarios() {
		List<Usuario> user = userRep.findAll();
		return ResponseEntity.ok(user);
	}
	
	@PostMapping("/test")
	public ResponseEntity<String> testJson(@RequestBody String qualquerCoisa) {
	    return ResponseEntity.ok("Funcionou! Recebido: " + qualquerCoisa);
	}
	
//	@PostMapping
//	@ResponseStatus(HttpStatus.CREATED)
//	public Usuario criarUsuario(@Valid @RequestBody Usuario user) {
//		return userRep.save(user);
//	}
	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario criarUsuario(@Valid @RequestBody Usuario user) {
        return userRep.save(user);
    }
	
	@GetMapping("/{id}")
	public ResponseEntity<Usuario> buscarPorId(@PathVariable Long id) {
		Optional<Usuario> user = userRep.findById(id);

		if (user.isPresent()) {
			return ResponseEntity.ok(user.get());
		}

		return ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Usuario> atualizar(@PathVariable Long id, @Valid @RequestBody Usuario user) {
		if (!userRep.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		user.setId(id);
		user = userRep.save(user);

		return ResponseEntity.ok(user);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deletar(@PathVariable Long id) {
		if (!userRep.existsById(id)) {
			return ResponseEntity.notFound().build();
		}

		userRep.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
