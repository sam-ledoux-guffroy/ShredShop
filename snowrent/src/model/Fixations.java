package model;

public final class Fixations implements Equipement {

	private final String id;
	private final double tarifJournalier;
	private final String marque;
	private final String nomModele;
	private final TailleFixation tailleFixation;
	private boolean disponible = true;
	private final SystemFixations systemFixations;

	public Fixations(String id, double tarifJournalier, TailleFixation tailleFixation, String marque, String nomModele, SystemFixations systemFixations) {
		this.id = id;
		this.tarifJournalier = tarifJournalier;
		this.marque = marque;
		this.nomModele = nomModele;
		this.tailleFixation = tailleFixation;
		this.systemFixations = systemFixations;
	}

	public String id() {
		return id;
	}

	public double tarifJournalier() {
		return tarifJournalier;
	}

	public TailleFixation tailleFixation() {
		return tailleFixation;
	}
	
	public SystemFixations systemFixations() {
		return systemFixations;
	}

	public String marque() {
		return marque;
	}

	public String nomModele() {
		return nomModele;
	}

	public boolean estDisponible() {
		return disponible;
	}

	public void louer() {
		disponible = false;
	}

	public void rendre() {
		disponible = true;
	}

}

