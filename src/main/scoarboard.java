package main;

public class scoarboard {

    @Override
    public int compareTo(int scoreother) {
        return Integer.compare(other.score, this.score);
    }

    @Override
    public String toString() {
        return nom + "," + score;
    }

    public static void addScoreToCSV(Personnage perso){
        int scorePerso=perso.get_Score();
    }
}
