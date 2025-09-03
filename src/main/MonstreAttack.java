package main;

public class MonstreAttack {
    static long damageBoss;
    public static void AttackBoss(Personnage monster, Personnage perso){
        int rdmKey = (int)(Math.random())*4;
        switch (rdmKey) {
            case 1,2:
                damageBoss = Compétences.attack(rdmKey, monster.getAttaque(), perso.getDefense(), perso.getEsquive(), monster.getTaux_Critique());
                System.out.println("Le Monstre vous a infligé " + damageBoss + "dégats");
                perso.setHp(Math.toIntExact(perso.getHp()-damageBoss));
                break;
            case 3:
                Compétences.defenseUp(monster);
                System.out.println("Le Monstre a augmenté sa défense de 5");
            default:
                break;
        }
        
    }
}
