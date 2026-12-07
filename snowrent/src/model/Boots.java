package model;

public final class Boots implements Equipement {

	private final String id;
	private final double tarifJournalier;
	private final String marque;
	private final String nomModele;
	private final int pointureEu;
	private boolean disponible = true;
	private final SystemLacet systemLacet;

	public Boots(String id, double tarifJournalier, int pointureEu, String marque, String nomModele, SystemLacet systemLacet) {
		this.id = id;
		this.tarifJournalier = tarifJournalier;
		this.marque = marque;
		this.nomModele = nomModele;
		this.pointureEu = pointureEu;
		this.systemLacet = systemLacet;
	}

	public String id() {
		return id;
	}

	public double tarifJournalier() {
		return tarifJournalier;
	}

	public int pointureEu() {
		return pointureEu;
	}
	
	public SystemLacet systemLacet() {
		return systemLacet;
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

