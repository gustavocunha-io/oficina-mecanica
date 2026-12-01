package br.gasc.enums;

import java.util.EnumSet;
import java.util.Set;

import static br.gasc.enums.Permissao.*;


/**
 * Enumeração utilizada para definir os tipo de usuários e distinguir as permissões que cada
 * um pode exercer no sistema
 */
public enum Papel {
	GERENTE(EnumSet.of(
		CONCLUIR_OS,
		REGISTRAR_PAGAMENTO,
		REMOVER_OS,
		EXCLUI_CLIENTES,
		REMOVER_PECAS
	)),

	RECEPCIONISTA(EnumSet.of(
		GERENCIAR_CLIENTE,
		GERENCIAR_VEICULO,
		GERENCIAR_PECA,
		CRIAR_OS,
		APROVAR_ORCAMENTO
	)),
	
	MECANICO(EnumSet.of(
		CONSULTAR_VEICULOS,
		REALIZAR_ORCAMENTO,
		SELECIONAR_SERVICOS_PECAS,
		REGISTRAR_RETIRADAS
	));
	
	private final Set<Permissao> permissoesSet;

	private Papel(Set<Permissao> permissoesSet) {
		this.permissoesSet = permissoesSet;
	}

	public Set<Permissao> getPermissoesSet() {
		return permissoesSet;
	}
	
	public boolean temPermissao(Permissao permissao) {
		return permissao != null && permissoesSet.contains(permissao);
	}
	
	public static final Papel obterPapel(String papel) {
		for(Papel p : values())
			if(p.toString().compareTo(papel) == 0)
				return p;
		return null;
	}
	
}