package br.gasc.dao;

import java.util.List;

public sealed interface CRUD<T> permits DAO {
	public void adiciona(T t);
	public void altera(T t);
	public void remove(T t);
	public T buscaPorId(Long id);
	public List<T> listaTodos();
}
