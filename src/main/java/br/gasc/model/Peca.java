package br.gasc.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

import static br.gasc.constantes.Constantes.*;

@Entity
public class Peca {
	@Id
	@SequenceGenerator(name = "id_peca", sequenceName = "seq_peca", allocationSize = 1)
	@GeneratedValue(generator = "id_peca", strategy = GenerationType.SEQUENCE)
	private Long id;
	
	@Column(nullable = false)
	private String nome;
	
	@NotEmpty(message = CAMPO_FORNECEDOR_VAZIO)
	@Column(nullable = false)
	private String fornecedor;
	
	@Column(nullable = false)
	private String marca;
	
	@Positive // Defini que quantidade tem que ser maior que zero.
	@Column(nullable = false)
	private Integer quantidade;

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

	public String getFornecedor() {
		return fornecedor;
	}

	public void setFornecedor(String fornecedor) {
		this.fornecedor = fornecedor;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public Integer getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}
	
}