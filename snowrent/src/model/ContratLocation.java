package model;

import java.util.List;
import java.time.LocalDate;
import exception.InvalidRiderDataException;

public record ContratLocation(String idContrat, RiderProfile rider, int nombreJours, List<Equipement> listeEquipements,
		LocalDate dateDebutLoc, double prixTotal, boolean retourne) {
	public ContratLocation {

		if (idContrat == null || idContrat.isBlank()) {
			throw new InvalidRiderDataException("Identifiant incorrect");
		}
		if (nombreJours <= 0) {
			throw new InvalidRiderDataException("Nombres de jours incorrect");
		}
		if (prixTotal < 0) {
			throw new InvalidRiderDataException("Prix incorrect");
		}
		if (rider == null) {
			throw new InvalidRiderDataException("Case Rider vide");
		}
		if (listeEquipements == null || listeEquipements.isEmpty()) {
			throw new InvalidRiderDataException("Case vide");
		}
		if (dateDebutLoc == null) {
			throw new InvalidRiderDataException("Date incorrecte");
		}
	}

	public ContratLocation marquerRetourne() {

		return new ContratLocation(idContrat, rider, nombreJours, listeEquipements, dateDebutLoc, prixTotal, true);

	}
}
