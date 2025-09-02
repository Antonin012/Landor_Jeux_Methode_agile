package main;

import org.junit.Test;

public class DefTest {
    public Personnage perso1 = new Personnage("lola", "Archer");

    @Test
    public void testDef(){
        System.out.println(perso1.getDefense());
        System.out.println("-----");
        Compétences.defenseUp(perso1);
        System.out.println(perso1.getDefense());

        System.out.println("-----");
        Compétences.resetdef(perso1);
        System.out.println(perso1.getDefense());

        System.out.println("-----");
        Compétences.resetdef(perso1);
        System.out.println(perso1.getDefense());

        System.out.println("-----");
        Compétences.defenseUp(perso1);
        Compétences.defenseUp(perso1);
        Compétences.defenseUp(perso1);
        System.out.println(perso1.getDefense());

        System.out.println("-----");
        Compétences.resetdef(perso1);
        System.out.println(perso1.getDefense());
    }
}
