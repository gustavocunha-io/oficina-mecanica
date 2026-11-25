package br.gasc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotEmpty;

import static br.gasc.constantes.Constantes.*;

import br.gasc.enums.Papel;

/**
 * Utilizador do sistema GASC de uma oficina mecânica
 */
@Entity
@Table(name = "usuario")
public class Usuario {
	@Id
	@SequenceGenerator(name = "id_usuario", sequenceName = "seq_usuario", allocationSize = 1)
	@GeneratedValue(generator = "id_usuario", strategy = GenerationType.SEQUENCE)
	private Long id;
	
	@NotEmpty(message = CAMPO_LOGIN_VAZIO)
	@Column(nullable = false)
	private String login;
	
	@Column(nullable = false)
	private String senha;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Papel papel;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public Papel getPapel() {
		return papel;
	}

	public void setPapel(Papel papel) {
		this.papel = papel;
	}
	
}