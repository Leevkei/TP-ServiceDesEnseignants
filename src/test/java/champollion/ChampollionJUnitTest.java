package champollion;
import java.util.Date;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;
    Salle salle;

	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");
        salle=new Salle("B105",30);
	}


	@Test
	public void testNouvelEnseignantSansService() {
		assertEquals(0, untel.heuresPrevues(),
                        "Un nouvel enseignant doit avoir 0 heures prévues");
	}

	@Test
	public void testAjouteHeures() {
                // 10h TD pour UML
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml),
                        "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

		// 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);

		assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
                         "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");

	}
    @Test
    public void testHeuresPrevues(){
        untel.ajouteEnseignement(uml, 10, 0, 0);
        untel.ajouteEnseignement(java, 0, 0, 20);
        assertEquals(15, untel.heuresPrevuesPourUE(uml));
        assertEquals(15, untel.heuresPrevuesPourUE(java));
        assertEquals(30, untel.heuresPrevues());
    }

    @Test
    public void testArrondi() {
        untel.ajouteEnseignement(uml, 0, 0, 1);
        assertEquals(1, untel.heuresPrevues());
    }

    @Test
    public void testEnSousService() {
        untel.ajouteEnseignement(uml, 0, 191, 0);
        assertTrue(untel.enSousService(), "191h : en sous-service");
    }

    @Test
    public void testPasEnSousService() {
        untel.ajouteEnseignement(uml, 0, 192, 0);
        assertFalse(untel.enSousService(), "192h : pas en sous-service");
    }

    @Test
    public void testResteAPlanifier() {
        untel.ajouteEnseignement(uml, 10, 20, 30);
        untel.ajouteEnseignement(java, 5, 5, 5);
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.CM));
        assertEquals(20, untel.resteAPlanifier(uml, TypeIntervention.TD));
        assertEquals(30, untel.resteAPlanifier(uml, TypeIntervention.TP));

        untel.ajouteIntervention(new Intervention(new Date(), 2, 8, salle, uml, untel, TypeIntervention.TD));
        untel.ajouteIntervention(new Intervention(new Date(), 2, 8, salle, uml, untel, TypeIntervention.CM));
        untel.ajouteIntervention(new Intervention(new Date(), 2, 8, salle, java, untel, TypeIntervention.TD));
        assertEquals(18, untel.resteAPlanifier(uml, TypeIntervention.TD));
    }

    @Test
    public void testInterventionDepasseServicePrevu() {
        untel.ajouteEnseignement(uml, 0, 4, 0);
        Intervention trop = new Intervention(new Date(), 5, 8, salle, uml, untel, TypeIntervention.TD);
        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(trop),
            "On ne peut pas planifier plus que le service prévu");
    }

    @Test
    public void testHeuresPrevuesPourUENonEnseignee() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        assertEquals(0, untel.heuresPrevuesPourUE(java),
            "Aucune heure prévue dans une UE où l'enseignant n'intervient pas");
    }

    @Test
    public void testPlanifierToutLeServicePrevu() {
        untel.ajouteEnseignement(uml, 0, 4, 0);
        untel.ajouteIntervention(new Intervention(new Date(), 4, 8, salle, uml, untel, TypeIntervention.TD));
        assertEquals(0, untel.resteAPlanifier(uml, TypeIntervention.TD),
            "On peut planifier exactement le service prévu");
    }

    @Test
    public void testDepassementApresPlusieursInterventions() {
        untel.ajouteEnseignement(uml, 0, 4, 0);
        untel.ajouteIntervention(new Intervention(new Date(), 3, 8, salle, uml, untel, TypeIntervention.TD));
        Intervention trop = new Intervention(new Date(), 2, 10, salle, uml, untel, TypeIntervention.TD);
        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(trop),
            "3h + 2h dépasse les 4h prévues");
    }

    @Test
    public void testInterventionDansUENonPrevue() {
        Intervention i = new Intervention(new Date(), 1, 8, salle, java, untel, TypeIntervention.CM);
        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(i),
            "Pas d'intervention dans une UE absente du service prévu");
    }

    @Test
    public void testInterventionDUnAutreEnseignant() {
        Enseignant autre = new Enseignant("autre", "autre@gmail.com");
        untel.ajouteEnseignement(uml, 0, 10, 0);
        Intervention i = new Intervention(new Date(), 2, 8, salle, uml, autre, TypeIntervention.TD);
        assertThrows(IllegalArgumentException.class, () -> untel.ajouteIntervention(i),
            "On ne peut pas ajouter l'intervention d'un autre enseignant");
    }

    @Test
    public void testInterventionAnnuleeNeComptePas() {
        untel.ajouteEnseignement(uml, 0, 10, 0);
        Intervention i = new Intervention(new Date(), 4, 8, salle, uml, untel, TypeIntervention.TD);
        untel.ajouteIntervention(i);
        assertEquals(6, untel.resteAPlanifier(uml, TypeIntervention.TD));
        i.setAnnulee(true);
        assertEquals(10, untel.resteAPlanifier(uml, TypeIntervention.TD),
            "Une intervention annulée ne compte plus");
    }
}
    }

}
