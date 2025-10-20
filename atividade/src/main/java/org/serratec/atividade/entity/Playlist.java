package org.serratec.atividade.entity;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="playlist")
public class Playlist {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message="Nome não pode ser nulo.")
	@Size(max=100, message="Nome pode ter no máximo 100 caracteres.")
	@Column(name="nome", nullable=false, length=100)
	@Schema(description = "Nome da Playlist", example = "Happy Musics")
	private String nome;
	
	@Size(max=150, message="A descricao pode ter no máximo 150 caracteres.")
	@Column(name="descricao", length=150)
	@Schema(description = "Descrição da Playlist", example = "Minhas músicas de agradecimento")
	private String descricao;
	
	@ManyToMany
	@JoinTable(name="playlist_musica", 
			joinColumns= @JoinColumn(name = "playlist_id"),
	        inverseJoinColumns = @JoinColumn(name = "musica_id"))
	private List<Musica> musica = new ArrayList<>(); /*ATENCAO*/

	@ManyToOne
	@JoinColumn(name="usuario_id")
	private Usuario usuario;
	
	public Playlist() {
		super();
	}

	public Playlist(Long id, @NotBlank String nome,
			@Size(max = 100, message = "A descricao  não ter entre 1 e 100 caracteres.") String descricao,
			List<Musica> musica, Usuario usuario) {
		super();
		this.id = id;
		this.nome = nome;
		this.descricao = descricao;
		this.musica = musica;
		this.usuario = usuario;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public List<Musica> getMusica() {
		return musica;
	}

	public void setMusica(List<Musica> musica) {
		this.musica = musica;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

}
