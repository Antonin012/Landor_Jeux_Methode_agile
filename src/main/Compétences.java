package main;

public class Compétences {
    private static int cpt = 0;
    public static long attack(int key, int attackStat, int defenseStat, int esquive, int tauxCrit, int intelligenceStat) {
        long result = 0;
        int rdmEsquive = (int)(Math.random()*101);
        int rdmTauxCrit = (int)(Math.random()*101);
        switch (key) {
            case 1:
            if(rdmEsquive > esquive){
                result = Math.round(((0.8 * (attackStat + intelligenceStat / 2)) * ((100 - defenseStat) * 0.01)));
            }
            if(rdmTauxCrit<=tauxCrit){
                result = Math.round(result*1.5);
            }
                break;
            case 2:
            if(rdmEsquive > esquive+20){
                result = Math.round((attackStat + intelligenceStat / 2) * ((100 - defenseStat) * 0.01));
            }
            if(rdmTauxCrit<=tauxCrit){
                result = Math.round(result*1.5);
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
