package service;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import model.RidingStyle;
import model.SkillLevel;

class riderDebutantFreestyleLegerTest {

	@Test
	void testCalcultaillePlanche() {
		CalculateurTaillePlanche tp = new CalculateurTaillePlanche();
		int resultat = tp.taillePlanche(160, SkillLevel.DEBUTANT, RidingStyle.FREESTYLE, 51);
		assertEquals(133, resultat);
	}
}
