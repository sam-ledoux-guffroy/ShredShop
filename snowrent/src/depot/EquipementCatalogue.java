package depot;

import java.util.Comparator;
import exception.EquipmentUnavailableException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.List;
import model.Snowboard;
import model.Equipement;

public class EquipementCatalogue {
	private final Map<String, Equipement> equipements = new HashMap<>();

	public void ajouterEquipement(Equipement e) {
		equipements.put(e.id(), e);
	}

	public Optional<Equipement> trouverParId(String id) {
		return Optional.ofNullable(equipements.get(id));
	}

	public boolean estDisponible(String id) {
		Equipement equipement = equipements.get(id);
		if (equipement == null) {
			throw new EquipmentUnavailableException("Équipement introuvable : " + id);
		}
		return equipement.estDisponible();
	}

	public void marquerEmprunte(String id) {
		Equipement equipement = equipements.get(id);
		if (equipement == null) {
			throw new EquipmentUnavailableException("Équipement introuvable : " + id);
		}
		equipement.louer();
	}

	public void rendre(String id) {
		Equipement equipement = equipements.get(id);
		if (equipement == null) {
			throw new EquipmentUnavailableException("Équipement introuvable : " + id);
		}
		equipement.rendre();
	}

	public List<Snowboard> trouverPlancheDisponible() {
		return equipements.values().stream().filter(i -> i instanceof Snowboard).map(i -> (Snowboard) i)
				.filter(g -> g.estDisponible()).toList();
	}

	public Optional<Snowboard> trouverTaillePlancheProche(int tailleCible, int tolerance) {
		return trouverPlancheDisponible().stream().filter(v -> Math.abs(v.taillePlanche() - tailleCible) <= tolerance)
				.min(Comparator.comparingInt(v -> Math.abs(v.taillePlanche() - tailleCible)));
	}

}
