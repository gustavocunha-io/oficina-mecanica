package br.gasc.model;

import java.time.Year;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.validation.constraints.PastOrPresent;

@Entity
public class Veiculo {
	@Id
	@SequenceGenerator(name = "id_veiculo", sequenceName = "seq_veiculo", allocationSize = 1)
	@GeneratedValue(generator = "id_veiculo", strategy = GenerationType.SEQUENCE)
	private Long id;

	@Column(nullable = false)
	private String marca;
	
	@Column(nullable = false)
	private String modelo;
	
	@Column(unique = true, nullable = false, length = 7)
	private String placa;
	
	@PastOrPresent // Defini que o ano não pode ser maior que o atual.
	@Column(name = "ano_fabricacao", nullable = false)
	private Year anoFabicacao;
	
	@Column(name = "ano_modelo", nullable = false)
	private Year anoModelo;
	
	@ManyToOne // Muitos carros podem pertencer a um cliente.
	@JoinColumn(name = "id_cliente", nullable = false)
	private Cliente cliente;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public Year getAnoFabicacao() {
		return anoFabicacao;
	}

	public void setAnoFabicacao(Year anoFabicacao) {
		this.anoFabicacao = anoFabicacao;
	}

	public Year getAnoModelo() {
		return anoModelo;
	}

	public void setAnoModelo(Year anoModelo) {
		this.anoModelo = anoModelo;
	}
	
}