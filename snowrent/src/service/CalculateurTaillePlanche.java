package service;

import model.SkillLevel;
import model.RidingStyle;

public class CalculateurTaillePlanche {
	
	private static final double COEF_TAILLE = 0.88;

	public int taillePlanche(int tailleRiderCm, SkillLevel skillLevel, RidingStyle ridingStyle) {
		
		
		if (tailleRiderCm <= 0) {
			throw new IllegalArgumentException("Taille invalide : " + tailleRiderCm);
		}
		
		double base = tailleRiderCm * COEF_TAILLE;
		double taille = base + skillLevel.ajustementCm() + ridingStyle.ajustementCm();
		return (int) Math.round(taille);
	}
}