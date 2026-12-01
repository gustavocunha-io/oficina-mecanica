package br.gasc.service;

import br.gasc.dao.JPAUtil;
import br.gasc.dao.UsuarioDAO;
import br.gasc.exception.RegraNegocioException;
import br.gasc.model.Usuario;
import br.gasc.utils.HashSenhaUtil;
import jakarta.persistence.EntityManager;

import static br.gasc.constantes.Constantes.*;

public class UsuarioService {
	private final UsuarioDAO usuarioDAO = new UsuarioDAO();
	
	public Usuario autenticar(Usuario usuario) throws RegraNegocioException {
		if(usuario == null || usuario.getLogin() == null || usuario.getSenha() == null)
			throw new RegraNegocioException(LOGIN_INVALIDO);
		
		EntityManager entityManager = new JPAUtil().getEntityManager();
		
		try {
			Usuario usuarioLogado = usuarioDAO.pesquisarPorLogin(entityManager, usuario.getLogin());
			
			if(usuarioLogado == null)
				throw new RegraNegocioException(LOGIN_INVALIDO);
			
			if(validarAutenticacao(usuario.getSenha(), usuarioLogado.getSenha()) == false)
				throw new RegraNegocioException(LOGIN_INVALIDO);
			
			System.out.println("Login realizado com sucesso!");
			
			return usuarioLogado;
		} finally {
			if(entityManager != null && entityManager.isOpen())
				entityManager.close();
		}
	}
	
	/**
	 * Valida os dados inseridos pelo usuário no login verificando se a senha limpa bate com a senha hash
	 * armazenado no banco de dados
	 * 
	 * @param senhaLimpa senha que o usuario inseriu no front.
	 * @param senhaHash senha criptografada armazenada no banco.
	 * @return
	 */
	private boolean validarAutenticacao(String senhaLimpa, String senhaHash) {
		return HashSenhaUtil.varificarSenha(senhaLimpa, senhaHash);
	}
}
