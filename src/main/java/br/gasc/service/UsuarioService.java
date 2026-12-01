package br.gasc.service;

import br.gasc.dao.JPAUtil;
import br.gasc.dao.UsuarioDAO;
import br.gasc.enums.Papel;
import br.gasc.exception.AcessoNegadoException;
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
	
	/**
	 * Analisa o papel requerido para realizar determinadas ações no sistema comparando com o papel que o usuário logado possui
	 * para definir se o mesmo pode acessar a funcionalidade solicitada ou não.
	 * 
	 * @param usuarioLogado usuário logado na sessão atual.
	 * @param papelNecessario papel que o usuário precisa ter para acessar o que foi requisitado.
	 * @return true se o usuário tem permissão
	 * @throws AcessoNegadoException excessão disparada ao ocorrer algum erro ou falta de permissão.
	 */
	public boolean verificarAcessoPagina(Usuario usuarioLogado, String papelNecessario) throws AcessoNegadoException {
		if(usuarioLogado == null || usuarioLogado.getPapel() == null || papelNecessario == null)
			throw new AcessoNegadoException("Erro: acesso negado!");
		
		if(!validarPermissao(usuarioLogado, papelNecessario))
			throw new AcessoNegadoException("Erro: acesso negado!");
		
		return true;
	}
	
	/**
	 * Método auxiliar para comparar o papel do usuário logado com o papel requerido.
	 *  
	 * @param usuarioLogado usuário logado na sessão atual.
	 * @param papelUsuario papel que o usuário precisa ter para acessar o que foi requisitado.
	 * @return true se o papel for valido, caso contrario, false
	 */
	private boolean validarPermissao(Usuario usuarioLogado, String papelUsuario) {
		Papel papel = Papel.obterPapel(papelUsuario);
		
		if(usuarioLogado.getPapel().equals(papel))
			return true;
		
		return false;
	}
	
}