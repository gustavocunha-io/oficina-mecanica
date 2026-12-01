package br.gasc.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {
	private static EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("oficina");
	
	public EntityManager getEntityManager() {
		return entityManagerFactory.createEntityManager();
	}
	
}
