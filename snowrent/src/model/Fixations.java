package model;

public record Fixations(String id, String marque, String nomModele, double tarifJournalier, TailleFixation taillePortée, SystemFixations systemFixations) implements Equipement {

}
