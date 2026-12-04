package depot;

import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.HashSet;
import java.util.Set;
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

	private final Set<String> equipementsEmpruntes = new HashSet<>();

	public boolean estDisponible(String id) {
		return !equipementsEmpruntes.contains(id);
	}

	public void marquerEmprunte(String id) {
		equipementsEmpruntes.add(id);
	}

	public void rendre(String id) {
		equipementsEmpruntes.remove(id);
	}

	public List<Snowboard> trouverPlancheDisponible() {
		return equipements.values().stream().filter(i -> i instanceof Snowboard).map(i -> (Snowboard) i)
				.filter(g -> !equipementsEmpruntes.contains(g.id())).toList();
	}

	public Optional<Snowboard> trouverTaillePlancheProche(int tailleCible, int tolerance) {
		return trouverPlancheDisponible().stream().filter(v -> Math.abs(v.longueurCm() - tailleCible) <= tolerance)
				.min(Comparator.comparingInt(v -> Math.abs(v.longueurCm() - tailleCible)));
	}

}
