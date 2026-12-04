package model;

public enum SkillLevel {
	DEBUTANT(-2), INTERMEDIAIRE(0), CONFIRME(2), EXPERT(5);

	private final int ajustementCm; 

	SkillLevel(int ajustementCm) { 
		this.ajustementCm = ajustementCm;
	}

	public int ajustementCm() { 
		return ajustementCm;
	}
}
