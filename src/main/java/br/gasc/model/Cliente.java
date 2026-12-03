package br.gasc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.NotEmpty;

import static br.gasc.constantes.Constantes.*;

@Entity
public class Cliente {
	@Id
	@SequenceGenerator(name = "id_cliente", sequenceName = "seq_cliente", allocationSize = 1)
	@GeneratedValue(generator = "id_cliente", strategy = GenerationType.SEQUENCE)
	private Long id;
	
	@Column(name = "nome_completo", nullable = false)
	private String nomeCompleto;
	
	@Column(nullable = false, length = 11)
	private String telefone;
	
	@Column(name = "placa_veiculo", nullable = false)
	private String placaVeiculo;
	
	@NotEmpty(message = CAMPO_EMAIL_VAZIO)
	@Column(nullable = false, length = 11)
	private String cpf;
	
	@Column(nullable = false)
	private String endereco;
	
	@Column(nullable = false)
	private String email;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNomeCompleto() {
		return nomeCompleto;
	}

	public void setNomeCompleto(String nomeCompleto) {
		this.nomeCompleto = nomeCompleto;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getPlacaVeiculo() {
		return placaVeiculo;
	}

	public void setPlacaVeiculo(String placaVeiculo) {
		this.placaVeiculo = (placaVeiculo != null) ? placaVeiculo.toUpperCase().trim() : null;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
	
}