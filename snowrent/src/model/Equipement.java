package model;

public sealed interface Equipement permits Snowboard, Boots, Fixations {
	String id();
    String marque();
    double tarifJournalier();
}
