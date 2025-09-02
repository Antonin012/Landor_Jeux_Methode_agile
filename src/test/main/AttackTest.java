package main;

import org.junit.Test;

public class AttackTest {
    long hp = 100;
    
    @Test
    public void testAttack(){
        hp = hp - Compétences.attack(2, 60, 20);
        System.out.println(hp);
        hp = hp - Compétences.attack(1, 60, 20);
        System.out.println(hp);
    }
}
