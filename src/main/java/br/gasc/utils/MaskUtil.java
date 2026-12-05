package br.gasc.utils;

public class MaskUtil {
	private static final String CPF_REGEX = "(\\d{3})\\.(\\d{3})\\.(\\d{3})-(\\d{2})";
	private static final String TELEFONE_REGEX = "\\((\\d{2})\\) *(\\d{5})-(\\d{4})";
	
	
	/**
	 * Método utilitario para verificar se o cpf possuí máscara aplicada, se sim remove e entrega uma string limpa
	 * para ser armazenada no banco de dados de forma limpa. 
	 * 
	 * @param cpf dado do cliente
	 * @return cpf sem formatação
	 */
	public static String removerMascaraCpf(String cpf) {
		if(cpf.matches(CPF_REGEX))
			return cpf.replaceAll(CPF_REGEX, "$1$2$3$4");
		return cpf;
	}
	
	/**
	 * Método utilitario para verificar se o telefone possuí máscara aplicada, se sim remove e entrega um string limpa
	 * para ser armazenada no banco de dados de forma limpa.
	 * 
	 * @param telefone dado do cliente
	 * @return telefon sem formatação
	 */
	public static String removerMascaraTelefone(String telefone) {
		if(telefone.matches(TELEFONE_REGEX))
			return telefone.replaceAll(TELEFONE_REGEX, "$1$2$3");
		return telefone;
	}
	
	public static void main(String[] args) {
		System.out.println(removerMascaraCpf("143.650.746-44"));
		System.out.println(removerMascaraTelefone("(32) 99938-4050"));
	}
}