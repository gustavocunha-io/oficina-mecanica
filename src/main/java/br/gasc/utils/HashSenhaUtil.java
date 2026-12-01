package br.gasc.utils;

import org.mindrot.jbcrypt.BCrypt;

public final class HashSenhaUtil {	
	public static boolean varificarSenha(String senhaLimpa, String senhaHash) {
		return BCrypt.checkpw(senhaLimpa, senhaHash);
	}
	
	public static String gerarSenha(String senha) {
		return BCrypt.hashpw(senha, BCrypt.gensalt());
	}
	
}
