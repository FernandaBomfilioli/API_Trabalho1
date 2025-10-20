package org.serratec.atividade.entity;

import java.util.ArrayList;
import java.util.List;

import org.serratec.atividade.enums.GeneroMusical;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="musica")
//@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id", scope =Playlist.class)
public class Musica {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="O titulo não pode ser nulo.")
	@Size(max=100, min=1, message="O titulo não ter entre 1 e 100 caracteres.")
	@Column(name="titulo", nullable=false, length=100)
	@Schema(description = "Título da Música", example = "Garota de Ipanema")
	private String titulo;
	
	@NotNull(message="O(s) minuto(s) não pode ser nulo.")
	@Column(name="minutos", nullable=false)
	@Schema(description = "Minutos de uma música", example = "4")
	private Integer minutos;
	
	@Valid
	@Enumerated(EnumType.STRING)
	@Schema(description = "Gerero da Música", example = "SAMBA")
	private GeneroMusical genero;
	
	@ManyToMany
	@JoinTable(name="musica_artista", 
			joinColumns= @JoinColumn(name = "musica_id"),
	        inverseJoinColumns = @JoinColumn(name = "artista_id"))
	private List<Artista> artistas = new ArrayList<>(); /*ATENCAO*/
	
	public Musica() {
		super();
	}

	public Musica(Long id,
			@NotBlank(message = "O titulo não pode ser nulo.") @Size(max = 100, min = 1, message = "O titulo não ter entre 1 e 100 caracteres.") String titulo,
			@NotNull(message = "O(s) minuto(s) não pode ser nulo.") Integer minutos, @Valid GeneroMusical genero) {
		super();
		this.id = id;
		this.titulo = titulo;
		this.minutos = minutos;
		this.genero = genero;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Integer getMinutos() {
		return minutos;
	}

	public void setMinutos(Integer minutos) {
		this.minutos = minutos;
	}

	public GeneroMusical getGenero() {
		return genero;
	}

	public void setGenero(GeneroMusical genero) {
		this.genero = genero;
	}
	
}
