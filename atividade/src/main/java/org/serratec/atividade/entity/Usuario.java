package org.serratec.atividade.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="usuario")
public class Usuario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="Nome não pode ser nulo.")
	@Size(max=100, message="Nome pode ter no máximo 100 caracteres.")
	@Column(name="nome", nullable=true, length=100)
	@Schema(description = "Nome do usuário", example = "Arnaldo Junior")
	private String nome;
	
	@Email
	@NotBlank(message="Email não pode ser nulo.")
//	@Size(max=100, message="Email pode ter no máximo 100 caracteres.")
	@Column(name="email", nullable=true, length=100)
	@Schema(description = "Email do uSuário", example = "arnl@exemplo.com")
	private String email;
	
	@JsonBackReference
	@OneToOne (mappedBy="usuario", cascade = CascadeType.PERSIST)
	private Perfil perfil;
	
	@OneToMany (mappedBy="usuario", cascade = CascadeType.PERSIST)
	private List<Playlist> playlists;

	public Usuario() {
		super();
	}

	public Usuario(Long id,
			@NotBlank(message = "Nome não pode ser nulo.") @Size(max = 100, message = "Nome pode ter no máximo 100 caracteres.") String nome,
			@Email @NotBlank(message = "Email não pode ser nulo.") @Size(max = 100, message = "Email pode ter no máximo 100 caracteres.") String email,
			Perfil perfil, List<Playlist> playlists) {
		super();
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.perfil = perfil;
		this.playlists = playlists;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
}
