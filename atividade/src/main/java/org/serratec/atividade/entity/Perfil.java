package org.serratec.atividade.entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="perfil")
public class Perfil {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message="Telefone não pode ser nulo.")
	@Size(max=13, message="Telefone pode ter no máximo 13 caracteres.")
	@Column(name="telefone", nullable=true, length=13)
	@Schema(description = "Telefone do usuário", example = "24 99212- 5689")
	private String telefone;
	
	@NotNull(message="Data de nascimento não pode ser nulo.")
	@Column(name="data_nascimento", nullable=true)
	@Schema(description = "Data de Nascimento do usuário - padrão EUA", example = "1999-07-11")
	private LocalDate dataNascimento;
	
	@JsonManagedReference
	@Embedded
	@OneToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

	public Perfil() {
		super();
	}

	public Perfil(Long id,
			@NotBlank(message = "Telefone não pode ser nulo.") @Size(max = 12, message = "Telefone pode ter no máximo 12 caracteres.") String telefone,
			@NotBlank(message = "Data de nascimento não pode ser nulo.") LocalDate dataNascimento, Usuario usuario) {
		super();
		this.id = id;
		this.telefone = telefone;
		this.dataNascimento = dataNascimento;
		this.usuario = usuario;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public LocalDate getDataNascimento() {
		return dataNascimento;
	}

	public void setDataNascimento(LocalDate dataNascimento) {
		this.dataNascimento = dataNascimento;
	}

}
