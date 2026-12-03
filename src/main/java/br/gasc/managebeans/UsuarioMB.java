package br.gasc.managebeans;

import java.io.Serializable;

import br.gasc.exception.AcessoNegadoException;
import br.gasc.exception.RegraNegocioException;
import br.gasc.model.Usuario;
import br.gasc.service.UsuarioService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import br.gasc.utils.FacesUtil;
import br.gasc.constantes.Constantes;

@Named(value = "usuarioMB")
@SessionScoped
public class UsuarioMB implements Serializable {
	private static final long serialVersionUID = 1L;
	private Usuario usuario = new Usuario();
	private Usuario usuarioLogado;
	private UsuarioService usuarioService = new UsuarioService();
	
	/**
	 * Realiza a ação de logar no sistema de acordo com os dados inseridos no front trantando as possíveis
	 * excessões de modo que sejam exibidas mensagens de erro ou sucesso.
	 * 
	 * @return o redirecionamento para a pagina inicial (home).
	 */
	public String logar() {
		try {
			usuarioLogado = usuarioService.autenticar(usuario);
			usuario = new Usuario();
			
			FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put(Constantes.CHAVE_USUARIO_LOGADO, usuarioLogado);
			
			return "home?faces-redirect=true";
		} catch (RegraNegocioException regraNegocioException) {
			FacesUtil.enviarMensagemErro(regraNegocioException.getMessage());
			return null;
		}
	}
	
	/**
	 * Realiza a ação de sair do usuário logado.
	 * @return o redirecionamento para a pagina de login.
	 */
	public String logout() {
		FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
		return "/login.xhtml?faces-redirect=true";
	}
	
	/**
	 * Verifica se há algum usuário logado no sistema
	 * @return {@code true}  se hover usuario logado, caso contrário, {@code false}.
	 */
	public boolean isLogado() {
		return usuarioLogado != null;
	}
	
	/**
	 * Envia as mensagem para o front-end exibi-las de modo que o usuário tenho um retorno ao utilizar o sistema.
	 * @param severity indice o nivel da mensagem (ERRO, ALERTA, ...). 
	 * @param mensagem exeplicação do excessão ocorrida. 
	 */
	private void enviarMensagem(FacesMessage.Severity severity, String mensagem) {
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, mensagem, null));
	}
	
	public boolean verificarAcessoPagina(String papelNecessario) {
		try {
			return usuarioService.verificarAcessoPagina(usuarioLogado, papelNecessario);
		} catch (AcessoNegadoException acessoNegadoException) {
			enviarMensagem(FacesMessage.SEVERITY_ERROR, acessoNegadoException.getMessage());
			return false;
		}
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Usuario getUsuarioLogado() {
		return usuarioLogado;
	}

	public void setUsuarioLogado(Usuario usuarioLogado) {
		this.usuarioLogado = usuarioLogado;
	}
	
}
