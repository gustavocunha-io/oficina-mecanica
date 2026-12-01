package br.gasc.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import br.gasc.model.Usuario;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@Repository
public class UsuarioDAO {
	
	/**
	 * Realiza a busca de um usuário no sistema de acordo com se login armazenado no banco de dados.
	 * 
	 * @param entityManager gerenciador de entidades ativo utilizado para criar e executar a consulta.
	 * @param login identificador único de cada cliente.
	 * @return {@link Usuario} correspondente ao login informado, ou, {@code null} caso não exista.
	 */
	public Usuario pesquisarPorLogin(EntityManager entityManager, String login) {	
		TypedQuery<Usuario> query = entityManager.createQuery("SELECT u FROM Usuario u WHERE u.login = :login", Usuario.class);
		query.setParameter("login", login);
		
		List<Usuario> usuariosList = query.getResultList();
		
		return usuariosList.isEmpty() ? null : usuariosList.get(0) ;
	}
	
}
