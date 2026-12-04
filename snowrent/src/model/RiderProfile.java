package model;
import exception.InvalidRiderDataException;

public record RiderProfile(int tailleCm, int poidsKg, int tailleChaussuresEU, SkillLevel skillLevel, RidingStyle ridingStyle) {
	public RiderProfile {
        if (tailleCm < 150) {
            throw new InvalidRiderDataException("Taille incohérente : " + tailleCm);
        }
        
        if (tailleCm > 205) {
            throw new InvalidRiderDataException("Taille incohérente : " + tailleCm);
        }

        
        if (poidsKg > 120) {
        	 throw new InvalidRiderDataException("Masse trop lourde : " + poidsKg);
    }
        
        if (poidsKg < 30) {
       	 throw new InvalidRiderDataException("Sélectionner un poids cohérent : " + poidsKg);
}
        
        if (tailleChaussuresEU < 30) {
          	 throw new InvalidRiderDataException("Pointure trop petit : " + tailleChaussuresEU);
   }
        
        if (tailleChaussuresEU > 50) {
         	 throw new InvalidRiderDataException("Pointure trop grande : " + tailleChaussuresEU);
  }
}}
