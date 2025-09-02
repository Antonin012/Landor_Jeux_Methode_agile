import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.jupiter.api.BeforeAll;

public class PersonnageTest {
    static Personnage Archer;
    static Personnage Chevalier;
    static Personnage Mage;
    static Personnage Voleur;

    @BeforeAll
    public static void setup(){
        Archer = new Personnage("Lucas", "Archer");
        Chevalier = new Personnage("Lola", "Chevalier");
        Mage = new Personnage("Mathéo", "Mage");
        Voleur = new Personnage("Liam", "Voleur");
    }

    @Test
    public void testPersonnage(){
        System.out.println(Archer.getAttaque());
    }
}
