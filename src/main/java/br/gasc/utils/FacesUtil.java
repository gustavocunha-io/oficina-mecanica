package br.gasc.utils;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;

public final class FacesUtil {
	private FacesUtil() {}
	
	/**
	 * Envia uma mensagem de erro para o front-end exibi-las de modo que o usuário tenho um retorno ao utilizar o sistema. 
	 * @param mensagem exeplicação do excessão ocorrida. 
	 */
	public static void enviarMensagemErro(String mensagem) {
		enviarMensagem(FacesMessage.SEVERITY_ERROR, mensagem);
	}
	
	/**
	 * Envia as mensagem para o front-end exibi-las de modo que o usuário tenho um retorno ao utilizar o sistema.
	 * @param severity indice o nivel da mensagem (ERRO, ALERTA, ...). 
	 * @param mensagem exeplicação do excessão ocorrida. 
	 */
	private static void enviarMensagem(FacesMessage.Severity severity, String mensagem) {
		FacesContext context = FacesContext.getCurrentInstance();
		
		if(context != null)
			context.addMessage(null, new FacesMessage(severity, mensagem, null));
	}
	
}