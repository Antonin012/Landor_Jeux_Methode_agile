package main;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class PersonnageTest {
    public Personnage Archer;
    public Personnage Chevalier;
    public Personnage Mage;
    public Personnage Voleur;

    @Test
    public void testPersonnage(){
        Archer = new Personnage("Lucas", "Archer");
        Chevalier = new Personnage("Lola", "Chevalier");
        Mage = new Personnage("Mathéo", "Mage");
        Voleur = new Personnage("Liam", "Voleur");
        assertTrue(Archer.getNom().equals("Lucas"));
        assertTrue(Archer.getHp()==80);
        assertTrue(Chevalier.getHp()==100);
        assertTrue(Mage.getHp()==120);
        System.out.println(Voleur.getEsquive());
    }
}
