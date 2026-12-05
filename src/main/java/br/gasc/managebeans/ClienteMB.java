package br.gasc.managebeans;

import java.io.Serializable;
import java.util.List;

import br.gasc.dao.ClienteDAO;
import br.gasc.model.Cliente;
import br.gasc.utils.MaskUtil;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

@Named(value = "clienteMB")
@ViewScoped
public class ClienteMB implements Serializable {
	private static final long serialVersionUID = 1L;
	private Cliente cliente = new Cliente();
	private List<Cliente> clientesList;
	
	public void salvar() {
		ClienteDAO clienteDAO = new ClienteDAO();
		
		cliente = removerMascaraDados(cliente);
		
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
		ClienteDAO clienteDAO = new ClienteDAO();
		this.clientesList = clienteDAO.listaTodos();
		return clientesList;
	}

	public void setClientesList(List<Cliente> clientesList) {
		this.clientesList = clientesList;
	}
	
	public Cliente removerMascaraDados(Cliente cliente) {
		if(cliente.getCpf() != null && cliente.getTelefone() != null) {
			cliente.setCpf(MaskUtil.removerMascaraCpf(cliente.getCpf()));
			cliente.setTelefone(MaskUtil.removerMascaraTelefone(cliente.getTelefone()));			
		}
		
		return cliente;
	}

}
