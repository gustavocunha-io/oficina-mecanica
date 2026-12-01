package br.gasc.filter;

import java.io.IOException;

import br.gasc.model.Usuario;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AutenticacaoFilter extends HttpFilter {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doFilter(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {
		String contextPath = request.getContextPath();
		String requestURI = request.getRequestURI();
		String pagina = requestURI.substring(contextPath.length());
		
		if(pagina.equals("/login.xhtml")) {
			chain.doFilter(request, response);
			return;
		}
		
		if(pagina.contains("/jakarta.faces.resource/") || pagina.startsWith("/resources/") || pagina.equals("/favicon.ico")) {
			chain.doFilter(request, response);
			return;
		}
		
		HttpSession session = request.getSession(false);
		boolean isLogado = session != null &&  Boolean.TRUE.equals(session.getAttribute("usuarioLogado"));
		
		if(!isLogado) {
			response.sendRedirect(String.format("%s/login.xhtml", contextPath));
			return;
		}
		
		chain.doFilter(request, response);
	}

}