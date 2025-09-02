package main;

import java.lang.Math.*;

public class Compétences {
    public static long attack(int key, int attackStat, int defenseStat) {
        long result = 0;
        switch (key) {
            case 1:
                result = Math.round(((0.8 * attackStat) * ((100 - defenseStat) * 0.01)));
                return result;
            case 2:
                result = attackStat;
            default:
                break;
        }
        return result;
    }
}
