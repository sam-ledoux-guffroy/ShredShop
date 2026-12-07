package model;

public final class Snowboard implements Equipement {

	private final String id;
	private final double tarifJournalier;
	private final String marque;
	private final String nomModele;
	private final int taillePlanche;
	private final ProfilPlanche profilPlanche;
	private boolean disponible = true;
	private final Flex flex;

	public Snowboard(String id, double tarifJournalier, int taillePlanche, String marque, String nomModele, ProfilPlanche profilPlanche, Flex flex) {
		this.id = id;
		this.tarifJournalier = tarifJournalier;
		this.marque = marque;
		this.nomModele = nomModele;
		this.taillePlanche = taillePlanche;
		this.profilPlanche = profilPlanche;
		this.flex = flex;
	}

	public String id() {
		return id;
	}

	public double tarifJournalier() {
		return tarifJournalier;
	}

	public int taillePlanche() {
		return taillePlanche;
	}
	
	public ProfilPlanche profilPlanche() {
		return profilPlanche;
	}
	
	public Flex flex() {
		return flex;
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
