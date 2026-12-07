import model.RidingStyle;
import model.SkillLevel;
import model.Snowboard;

import java.util.List;
import java.util.Optional;

import depot.EquipementCatalogue;
import model.ContratLocation;
import model.Flex;
import model.Poids;
import model.ProfilPlanche;
import model.RiderProfile;
import service.CalculateurTaillePlanche;
import service.ServiceLocation;

public class Main {
	public static void main(String[] args) {
        CalculateurTaillePlanche ctp = new CalculateurTaillePlanche();      
        int resultat = ctp.taillePlanche(195, SkillLevel.EXPERT, RidingStyle.POWDER, 90); 
        System.out.println("Taille de la planche : " + resultat); 
        
        EquipementCatalogue catalogue = new EquipementCatalogue();
        Snowboard sb1 = new Snowboard("SB-01", 25.0, 150, "Burton", "Custom", ProfilPlanche.CAMBER, Flex.MEDIUM);
        catalogue.ajouterEquipement(sb1);
        Snowboard sb2 = new Snowboard("SB-02", 25.0, 169, "Burton", "Custom", ProfilPlanche.ROCKER, Flex.SOFT);
        catalogue.ajouterEquipement(sb2);
        Snowboard sb3 = new Snowboard("SB-03", 25.0, 158, "Burton", "Custom", ProfilPlanche.HYBRID, Flex.RIGIDE);
        catalogue.ajouterEquipement(sb3);
        
        System.out.println("Dispo : " + catalogue.trouverPlancheDisponible().size());
        catalogue.marquerEmprunte("SB-02");
        
        System.out.println("Dispo : " + catalogue.trouverPlancheDisponible().size());
        catalogue.rendre("SB-02");
        
        System.out.println("Dispo : " + catalogue.trouverPlancheDisponible().size());
        //catalogue.marquerEmprunte("SB-99");
        
        Optional<Snowboard> trouvee = catalogue.trouverTaillePlancheProche(160, 3);
        System.out.println("Planche proche : " + trouvee.get().id());
        
        ServiceLocation service = new ServiceLocation(catalogue);
        RiderProfile paul = new RiderProfile(175, 90, 42, SkillLevel.EXPERT, RidingStyle.POWDER);
        
        ContratLocation contrat = service.louer(paul, List.of("SB-01"), 3);
        System.out.println("Contrat : " + contrat.idContrat() + " - Prix : " + contrat.prixTotal());
        System.out.println("Dispo : " + catalogue.trouverPlancheDisponible().size());
        
        ContratLocation contratRendu = service.rendre("C-1");
        System.out.println("Rendu : " + contratRendu.retourne());
        System.out.println("Dispo : " + catalogue.trouverPlancheDisponible().size());
    }
}
