package br.gasc.utils;

import org.mindrot.jbcrypt.BCrypt;

public final class HashSenhaUtil {
	private static final int SALTO = 12;
	
	public static boolean varificarSenha(String senhaLimpa, String senhaHash) {
		return BCrypt.checkpw(senhaLimpa, senhaHash);
	}
	
	public static String gerarSenha(String senha) {
		return BCrypt.hashpw(senha, BCrypt.gensalt(SALTO));
	}
	
}
