package main;

public class Compétences {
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
}
