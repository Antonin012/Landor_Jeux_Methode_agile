package main;

public class Compétences {
    private static int cpt = 0;
    public static long attack(int key, int attackStat, int defenseStat, int esquive) {
        long result = 0;
        int rdm = (int)(Math.random()*101);
        switch (key) {
            case 1:
            if(rdm > esquive){
                result = Math.round(((0.8 * attackStat) * ((100 - defenseStat) * 0.01)));
            }
                break;
            case 2:
            if(rdm > esquive+20){
                result = Math.round(attackStat * ((100 - defenseStat) * 0.01));
            }
                break;
        }
        return result;
    }

    public static void defenseUp(Personnage perso){
        perso.setDefense(perso.getDefense()+5);
        cpt++;
    }

    public static void resetdef(Personnage perso){
        perso.setDefense(perso.getDefense()-5*cpt);
        cpt = 0;
    }
}
