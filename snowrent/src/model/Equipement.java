package model;

public sealed interface Equipement permits Snowboard, Boots, Fixations {
	String id();
    String marque();
    String nomModele();
    double tarifJournalier();
    boolean estDisponible();
    void louer();
    void rendre ();
}
