package br.gasc.dao;

import java.util.List;

import br.gasc.model.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaQuery;

public non-sealed class DAO<T> implements CRUD<T> {
	private final Class<T> classe;
	
	
	public DAO(Class<T> classe) {
		this.classe = classe;
	}

	@Override
	public void adiciona(T t) {
		EntityManager entityManager = new JPAUtil().getEntityManager();
		
		try {
			entityManager.getTransaction().begin();
			entityManager.persist(t);
			entityManager.getTransaction().commit();
		} finally {
			entityManager.close();
		}
	}

	@Override
	public void altera(T t) {
		EntityManager entityManager = new JPAUtil().getEntityManager();
		
		try {
			entityManager.getTransaction().begin();
			entityManager.merge(t);
			entityManager.getTransaction().commit();
		} finally {
			entityManager.close();
		}
	}

	@Override
	public void remove(T t) {
		EntityManager entityManager = new JPAUtil().getEntityManager();
		
		try {
			entityManager.getTransaction().begin();
			entityManager.remove(t);
			entityManager.getTransaction().commit();
		} finally {
			entityManager.close();
		}
	}

	@Override
	public T buscaPorId(Long id) {
		EntityManager entityManager = new JPAUtil().getEntityManager();
		
		try {
			return entityManager.find(classe, id);
		} finally {
			entityManager.close();
		}
	}

	@Override
	public List<T> listaTodos() {
		EntityManager entityManager = new JPAUtil().getEntityManager();
		try {
			CriteriaQuery<T> query = entityManager.getCriteriaBuilder().createQuery(classe);
			query.select(query.from(classe));
			List<T> resultado = entityManager.createQuery(query).getResultList();
			
	        System.out.println("DEBUG DAO: Encontrou " + resultado.size() + " registros no banco.");
	        
			return entityManager.createQuery(query).getResultList();
		} finally {
			entityManager.close();
		}
	}
	
}