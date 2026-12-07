package service;

import exception.InvalidRiderDataException;

import model.SkillLevel;
import model.Poids;
import model.RidingStyle;

public class CalculateurTaillePlanche {

	private static final double COEF_TAILLE = 0.88;
	private static final int POIDS_MAX_LEGER = 55;
	private static final int POIDS_MIN_LOURD = 85;

	public int taillePlanche(int tailleRiderCm, SkillLevel skillLevel, RidingStyle ridingStyle, int poidsKg) {

		if (tailleRiderCm <= 0) {
			throw new InvalidRiderDataException("Taille invalide : " + tailleRiderCm);
		}
		
		if (poidsKg <= 0) {
			throw new InvalidRiderDataException("Poids invalide : " + poidsKg);
		}

		double base = tailleRiderCm * COEF_TAILLE;
		Poids categorie = trancheDepuisPoids(poidsKg);
		double taille = base + skillLevel.ajustementCm() + ridingStyle.ajustementCm() + categorie.ajustementCm();
		return (int) Math.round(taille);

	}

	private Poids trancheDepuisPoids(int poidsKg) {
		if (poidsKg < POIDS_MAX_LEGER) {
			return Poids.LEGER;
		} else if (poidsKg > POIDS_MIN_LOURD) {
			return Poids.LOURD;
		} else {
			return Poids.MOYEN;
		}
	}
}