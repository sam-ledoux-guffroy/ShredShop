package model;

public enum Poids {
	LEGER(-4), MOYEN(0), LOURD(+4);
	
	private final int poidsKg; 

	Poids(int ajustementCm) { 
		this.poidsKg = ajustementCm;
	}

	public int ajustementCm() { 
		return poidsKg;
	}
}
