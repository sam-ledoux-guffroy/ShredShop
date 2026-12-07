package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import depot.EquipementCatalogue;
import exception.EquipmentUnavailableException;
import model.ContratLocation;
import model.Equipement;
import model.RiderProfile;

public class ServiceLocation {

	private final EquipementCatalogue equipementCatalogue;
	private final CalculateurPrix calculateurPrix = new CalculateurPrix();
	private final Map<String, ContratLocation> contrats = new HashMap<>();

	public ServiceLocation(EquipementCatalogue equipementCatalogue) {
		this.equipementCatalogue = equipementCatalogue;
	}

	public ContratLocation louer(RiderProfile rider, List<String> idsEquipements, int nombreJours) {
		for (String id : idsEquipements) {
			if (!equipementCatalogue.estDisponible(id)) {
				throw new EquipmentUnavailableException("Equipement déjà emprunté : " + id);
			}
		}

		List<Equipement> equipementsEmpruntes = new ArrayList<>();
		for (String id : idsEquipements) {
			equipementCatalogue.marquerEmprunte(id);
			Equipement equipement = equipementCatalogue.trouverParId(id).get();
			equipementsEmpruntes.add(equipement);
		}

		double prix = calculateurPrix.prixDeBase(equipementsEmpruntes, nombreJours, rider.ridingStyle(), rider.skillLevel());

		String idContrat = "C-" + (contrats.size() + 1);

		ContratLocation contrat = new ContratLocation(idContrat, rider, nombreJours, equipementsEmpruntes,
				LocalDate.now(), prix, false);

		contrats.put(idContrat, contrat);
		return contrat;
	}
	
	public ContratLocation rendre(String idContrat) {

		ContratLocation contrat = contrats.get(idContrat);
		if (contrat == null) {
			throw new IllegalArgumentException("Contrat introuvable : " + idContrat);
		}

		for (Equipement e : contrat.listeEquipements()) {
			equipementCatalogue.rendre(e.id());
		}

		ContratLocation contratRendu = contrat.marquerRetourne();
		contrats.put(idContrat, contratRendu);
		return contratRendu;
	}
	
}