package br.gasc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import br.gasc.dao.DAO;
import br.gasc.exception.RegraNegocioException;
import br.gasc.model.Peca;

import br.gasc.constantes.Constantes;

@Service
public class PecaService {
	private DAO<Peca> pecaDAO = new DAO<Peca>(Peca.class);

	/**
	 * Realiza a ação de cadastrar uma peça no banco de dados validando o valor recebido,
	 * se for recebido algum valor requerido, dispara uma excessão para tratar o erro
	 * 
	 * @param peca objeto a ser inserido no banco dados.
	 * @throws RegraNegocioException exceção disparada ao se obter algum erro
	 */
	public void cadastrarPeca(Peca peca) throws RegraNegocioException {
		if(peca == null)
			throw new RegraNegocioException(Constantes.MSG_ERRO_CADASTRAR);
		pecaDAO.adiciona(peca);			
	}
	
	/**
	 * Realiza a ação de alterar uma peça no banco de dados validando o valor recebido,
	 * se for recebido algum valor requerido, dispara uma excessão para tratar o erro
	 * 
	 * @param peca objeto a ser inserido no banco dados.
	 * @throws RegraNegocioException exceção disparada ao se obter algum erro
	 */
	public void alterarPeca(Peca peca) throws RegraNegocioException {
		if(peca == null)
			throw new RegraNegocioException(Constantes.MSG_ERRO_ALTERAR);
		pecaDAO.altera(peca);
	}
	
	/**
	 * Retorna uma lista com todas as pecas cadastradas no banco de dados.
	 * 
	 * @return lista de pecas
	 */
	public List<Peca> listarPecas() {
		return pecaDAO.listaTodos();
	}
}
