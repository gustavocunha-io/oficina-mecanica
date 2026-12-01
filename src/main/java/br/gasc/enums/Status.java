package br.gasc.enums;

public enum Status {
	AGENDADA("Agendada"),
	INICIADA("Iniciada"),
	CONCLUIDA("Concluída"),
	PAGA("Paga");
	
	private final String descricao;

	private Status(String descricao) {
		this.descricao = descricao;
	}

	public String getDescricao() {
		return descricao;
	}
	
	public static Status obterStatus(String status) {
		for(Status s : values())
			if(s.getDescricao().equals(status))
				return s;
		return null;
	}
	
}
