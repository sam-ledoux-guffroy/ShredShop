package model;

import exception.InvalidRiderDataException;

public record RiderProfile(int tailleCm, int poidsKg, int tailleChaussuresEU, SkillLevel skillLevel,
		RidingStyle ridingStyle) {

	private static final int TAILLE_MAX = 204;
	private static final int TAILLE_MIN = 150;
	private static final int POIDS_KG_MIN = 50;
	private static final int POIDS_KG_MAX = 119;
	private static final int POINTURE_EU_MIN = 30;
	private static final int POINTURE_EU_MAX = 50;

	public RiderProfile {
		if (tailleCm < TAILLE_MIN || tailleCm > TAILLE_MAX) {
			throw new InvalidRiderDataException("Taille incohérente : " + tailleCm);
		}

		if (poidsKg < POIDS_KG_MIN || poidsKg > POIDS_KG_MAX) {
			throw new InvalidRiderDataException("Sélectionner un poids cohérent : " + poidsKg);
		}

		if (tailleChaussuresEU < POINTURE_EU_MIN || tailleChaussuresEU > POINTURE_EU_MAX) {
			throw new InvalidRiderDataException("Pointure incohérente : " + tailleChaussuresEU);
		}
	}
}
