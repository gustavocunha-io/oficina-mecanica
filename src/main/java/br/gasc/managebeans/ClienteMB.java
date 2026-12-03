package br.gasc.managebeans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.gasc.dao.ClienteDAO;
import br.gasc.model.Cliente;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named(value = "clienteMB")
@ViewScoped
public class ClienteMB implements Serializable {
	private static final long serialVersionUID = 1L;
	private Cliente cliente = new Cliente();
	private List<Cliente> clientesList = new ArrayList<Cliente>();
	
	public void salvar() {
		ClienteDAO clienteDAO = new ClienteDAO();
		
		if(cliente.getId() == null)
			clienteDAO.adiciona(cliente);
		else
			clienteDAO.altera(cliente);
		
		this.cliente = new Cliente();
		this.clientesList = clienteDAO.listaTodos();
	}
	
	public void cancelar() {
		this.cliente = new Cliente();
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public List<Cliente> getClientesList() {
		return clientesList;
	}

	public void setClientesList(List<Cliente> clientesList) {
		this.clientesList = clientesList;
	}

}
