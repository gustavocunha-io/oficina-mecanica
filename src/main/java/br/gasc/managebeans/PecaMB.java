package br.gasc.managebeans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import br.gasc.exception.RegraNegocioException;
import br.gasc.model.Peca;
import br.gasc.service.PecaService;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;

import br.gasc.utils.FacesUtil;

@Named(value = "pecaMB")
@ViewScoped
public class PecaMB implements Serializable {
	private static final long serialVersionUID = 1L;

	private PecaService pecaService = new PecaService();
	private Peca peca = new Peca();
	private List<Peca> pecasList;
	
	public void salvar() {
		try {
			if(peca.getId() == null)
				pecaService.cadastrarPeca(peca);
			else
				pecaService.alterarPeca(peca);
		
			this.peca = new Peca();
			this.pecasList = pecaService.listarPecas();
		} catch (RegraNegocioException regraNegocioException) {
			  FacesUtil.enviarMensagemErro(regraNegocioException.getMessage());
		}
	}
	
	public void cancelar() {
		this.peca = new Peca();
	}
	
	public Peca getPeca() {
		return peca;
	}

	public void setPeca(Peca peca) {
		this.peca = peca;
	}
	
	public List<Peca> getPecasList() {
		PecaService pecaService = new PecaService();
		this.pecasList = pecaService.listarPecas();
		return pecasList;
	}

	public void setPecasList(List<Peca> pecasList) {
		this.pecasList = pecasList;
	}
	
}