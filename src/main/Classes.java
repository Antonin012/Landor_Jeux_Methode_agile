package main;



import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public enum Classes {
    Archer(80,40,10,30,50,0),
    Chevalier(100,30,30,15,30,0),
    Mage(120,10,10,30,40,40),
    Voleur(80,20,15,50,30,0),
    Sbire(50,10,5,10,10,0),
    Boss1(100,15,15,10,10,0),
    Boss2(200,25,20,15,15,0),
    Boss3(300,30,25,20,20,0),
    Boss4(450,40,30,30,25,0),
    Boss5(600,50,35,35,35,0);

    private int HP;
    private int ATTAQUE;
    private int DEFENSE;
    private int ESQUIVE;
    private int TAUX_CRITIQUE;
    private int INTELLIGENCE;

    Classes(int HP,int ATTAQUE,int DEFENSE,int ESQUIVE,int TAUX_CRITIQUE,int INTELLIGENCE) {
        this.HP=HP;
        this.ATTAQUE=ATTAQUE;
        this.DEFENSE=DEFENSE;
        this.ESQUIVE=ESQUIVE;
        this.TAUX_CRITIQUE=TAUX_CRITIQUE;
        this.INTELLIGENCE=INTELLIGENCE;
    }

    public int getHP() {return HP;}
    public int getATTAQUE() {return ATTAQUE;}
    public int getDEFENSE() {return DEFENSE;}
    public int getESQUIVE() {return ESQUIVE;}
    public int getTAUX_CRITIQUE() {return TAUX_CRITIQUE;}
    public int getINTELLIGENCE() {return INTELLIGENCE;}

    static int milieu = 1;
    public static String affichage() {

        


        int perso = 1;
        String text = "";
        int nb = 1;
        //
        //for(int i = 0; i<4; i++){
        for (Classes classe: Classes.values()) {
            if(nb>4){
                return text;
            } else {
                String stats = classe +": HP : " + classe.getHP() + ", ATTAQUE : " + classe.getATTAQUE() + ", DEFENSE : " + classe.getDEFENSE() + ", ESQUIVE : " + classe.getESQUIVE() + ", TAUX DE CRITIQUE : " + classe.getTAUX_CRITIQUE() + ", INTELLIGENCE : " + classe.getINTELLIGENCE() + "\n";
                text += ascii_perso(perso,stats,milieu);/**classe +": HP : " + classe.getHP() + ", ATTAQUE : " + classe.getATTAQUE() + "DEFENSE : " + classe.getDEFENSE() + ", ESQUIVE : " + classe.getESQUIVE() + ", TAUX DE CRITIQUE : " + classe.getTAUX_CRITIQUE() + ", INTELLIGENCE : " + classe.getINTELLIGENCE() + "\n";**/
            }
            milieu++;
            perso++;
        
            nb ++;
        }
        return text;
    }
        
    public static String ascii_perso(int nb,String stats, int milieu){
        String text = "";

        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/"+nb+".txt"))) {
            String line;
            int premiere = 0;
            int centre = 0;
            while ((line = br.readLine()) != null) {
                if ((milieu<5 && milieu>0) && premiere == 0){
                    text += "perso " + milieu;
                } 
                if (centre == 7){
                    text += line;
                    text +=  "            " + stats;
                } else {
                    text += line + "\n";   // affiche la ligne
                }
                try {
                    Thread.sleep(5);      // délai 100 ms avant la ligne suivante
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                centre++;
                milieu ++;
                premiere++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return text;
    }
}

//nom(HP,ATTAQUE,DEFENSE,ESQUIVE,TAUX_CRITIQUE,INTELLIGENCE)