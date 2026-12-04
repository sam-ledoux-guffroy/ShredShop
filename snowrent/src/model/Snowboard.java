package model;

public record Snowboard(String id, String marque, String nomModele, double tarifJournalier, int longueurCm, ProfilPlanche profil, Flex flex) implements Equipement{
}
