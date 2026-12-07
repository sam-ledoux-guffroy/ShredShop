package service;

import exception.InvalidRiderDataException;

import java.util.List;
import model.Equipement;
import model.RidingStyle;
import model.SkillLevel;

public class CalculateurPrix {

	private static final int JOURS_MIN_REMISE = 6;
	private static final double COEF_REMISE_PRIX = 0.90;
	private static final double MAJORATION_PRIX_EXPERT_OU_POWDER = 5;

	public double prixDeBase(List<Equipement> equipements, int jours, RidingStyle riderStyle, SkillLevel level) {

		if (jours <= 0) {
			throw new exception.InvalidRiderDataException("Durée location invalide : " + jours);
		}

		double total = 0;
		for (Equipement e : equipements) {
			total += e.tarifJournalier();
		}

		double prix = total * jours;

		if (jours >= JOURS_MIN_REMISE) {
			prix = prix * COEF_REMISE_PRIX;
		}

		if (riderStyle == RidingStyle.POWDER || level == SkillLevel.EXPERT) {
			prix = prix + MAJORATION_PRIX_EXPERT_OU_POWDER;
		}

		return prix;
	}
}
