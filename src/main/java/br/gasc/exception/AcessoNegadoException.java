package br.gasc.exception;

public class AcessoNegadoException extends Exception {
	private static final long serialVersionUID = 1L;

	public AcessoNegadoException(String mensagem) {
		super(mensagem);
	}
	
}