package org.serratec.atividade.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="artista")
public class Artista {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="Nome artista não pode ser nulo.")
	@Size(max=100, message="Nome pode ter no máximo 100 caracteres.")
	@Column(name="nome", nullable=false, length=100)
	@Schema(description = "Nome do Artista", example = "Elis Regina")
	private String nome;
	
	@NotBlank(message="Nacionalidade não pode ser nulo.")
	@Size(max=50, message="Nacionalidade pode ter no máximo 50 caracteres.")
	@Column(name="nacionalidade", nullable=false, length=50)
	@Schema(description = "Nacionalidade do Artista", example = "Brasileiro/Indiano/...")
	private String nacionalidade;
	
	@JsonBackReference
	@ManyToMany(mappedBy= "artistas")
	private List<Musica> musicas = new ArrayList<>();

	public Artista() {
		super();
	}

	public Artista(Long id,
			@NotBlank(message = "Nome não pode ser nulo.") @Size(max = 100, message = "Nome pode ter no máximo 100 caracteres.") String nome,
			@NotBlank(message = "Nacionalidade não pode ser nulo.") @Size(max = 50, message = "Nacionalidade pode ter no máximo 50 caracteres.") String nacionalidade,
			List<Musica> musicas) {
		super();
		this.id = id;
		this.nome = nome;
		this.nacionalidade = nacionalidade;
		this.musicas = musicas;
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

	public String getNacionalidade() {
		return nacionalidade;
	}

	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}
	
}
