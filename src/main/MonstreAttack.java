package main;

public class MonstreAttack {
    static long damageBoss;
    public static void AttackBoss(Personnage monster, Personnage perso){
        int rdmKey = (int)(Math.random())*3 + 1;
            if(rdmKey== 1 || rdmKey == 2){
                damageBoss = Compétences.attack(rdmKey, monster.getAttaque(), perso.getDefense(), perso.getEsquive(), monster.getTaux_Critique());
                System.out.println("Le Monstre vous a infligé " + damageBoss + " dégats");
                perso.setHp(Math.toIntExact(perso.getHp()-damageBoss));
            }
            if(rdmKey == 3){
                Compétences.defenseUp(monster);
                System.out.println("Le Monstre a augmenté sa défense de 5");
            }
        
    }
}
