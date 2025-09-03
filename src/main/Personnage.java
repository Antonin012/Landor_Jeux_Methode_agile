package main;

import java.util.HashMap;

public class Personnage implements Comparable<Personnage>{
    private String nom;
    private String classe;
    private int Hp;
    private int HpMax;
    private int Attaque;
    private int Defense;
    private int Esquive;
    private int Taux_Critique;
    private int Intelligence;
    
    private int level = 0;
    private int xp = 0;
    private int xpmax = 50;
    private int score=0;

    private int gold;

    private int tps_Bonus_Attaque;
    private int tps_Bonus_Defense;
    private int tps_Bonus_Intelligence;

    private int nb_Stat_Bonus_Attaque;
    private int nb_Stat_Bonus_Defense;
    private int nb_Stat_Bonus_Intelligence;

    private boolean object_Attaque;
    private boolean object_Protection;
    private boolean object_Intelligence;
    private boolean object_Esquive;
    private boolean object_Taux_Critique;
    private int stat_Object_Attaque;
    private int stat_Object_Protection;
    private int stat_Object_Intelligence;

    public Personnage(String nom,String classe){
        this.nom = nom;
        this.classe = classe;
        this.Hp = Classes.valueOf(classe).getHP();
        this.HpMax = Classes.valueOf(classe).getHP();
        this.Attaque = Classes.valueOf(classe).getATTAQUE();
        this.Defense = Classes.valueOf(classe).getDEFENSE();
        this.Esquive = Classes.valueOf(classe).getESQUIVE();
        this.Taux_Critique = Classes.valueOf(classe).getTAUX_CRITIQUE();
        this.Intelligence = Classes.valueOf(classe).getINTELLIGENCE();
        this.tps_Bonus_Attaque = 0;
        this.tps_Bonus_Defense = 0;
        this.tps_Bonus_Intelligence = 0;
        this.nb_Stat_Bonus_Attaque = 0;
        this.nb_Stat_Bonus_Defense = 0;
        this.nb_Stat_Bonus_Intelligence = 0;
        this.gold = 0;
        this.object_Attaque = false;
        this.object_Protection = false;
        this.object_Intelligence = false;
        this.object_Esquive = false;
        this.object_Taux_Critique = false;
        this.stat_Object_Attaque = 0;
        this.stat_Object_Protection = 0;
        this.stat_Object_Intelligence = 0;
        this.score=0;
    }

    public Personnage(String nom,String classe,int score){
        this.nom=nom;
        this.classe=classe;
        this.score=score;
    }
    
    public String getClasseName() {return classe;}
    public int getAttaque() {return Attaque;}
    public int getDefense() {return Defense;}
    public int getEsquive() {return Esquive;}
    public int getHp() {return Hp;}
    public int getIntelligence() {return Intelligence;}
    public String getNom() {return nom;}
    public int getTaux_Critique() {return Taux_Critique;}
    public int getLevel() {return level;}
    public int getXp() {return xp;}
    public int getXpmax() {return xpmax;}
    public int getHpMax() {return HpMax;}
    public int getGold() {return gold;}
    public int getTps_Bonus_Attaque() {return tps_Bonus_Attaque;}
    public int getTps_Bonus_Defense() {return tps_Bonus_Defense;}
    public int getTps_Bonus_Intelligence() {return tps_Bonus_Intelligence;}
    public int getNb_Stat_Bonus_Attaque() {return nb_Stat_Bonus_Attaque;}
    public int getNb_Stat_Bonus_Defense() {return nb_Stat_Bonus_Defense;}
    public int getNb_Stat_Bonus_Intelligence() {return nb_Stat_Bonus_Intelligence;}
    public boolean getobject_Attaque() {return object_Attaque;}
    public boolean getobject_Protection() {return object_Protection;}
    public boolean getobject_Intelligence() {return object_Intelligence;}
    public boolean getobject_Esquive() {return object_Esquive;}
    public boolean getobject_Taux_Critique() {return object_Taux_Critique;}
    public int getStat_Object_Attaque() {return stat_Object_Attaque;}
    public int getStat_Object_Intelligence() {return stat_Object_Intelligence;}
    public int getStat_Object_Protection() {return stat_Object_Protection;}
    public int get_Score(){return score;}

    public void setAttaque(int attaque) {Attaque = attaque;}
    public void setDefense(int defense) {Defense = defense;}
    public void setEsquive(int esquive) {Esquive = esquive;}
    public void setHp(int hp) {Hp = hp;}
    public void setIntelligence(int intelligence) {Intelligence = intelligence;}
    public void setTaux_Critique(int taux_Critique) {Taux_Critique = taux_Critique;}
    public void setLevel(int level) {this.level = level;}
    public void setXp(int xp) {this.xp = xp;}
    public void setXpmax(int xpmax) {this.xpmax = xpmax;}
    public void setHpMax(int hpMax) {HpMax = hpMax;}
    public void setGold(int gold) {this.gold = gold;}
    public void setTps_Bonus_Attaque(int tps_Bonus_Attaque) {this.tps_Bonus_Attaque = tps_Bonus_Attaque;}
    public void setTps_Bonus_Defense(int tps_Bonus_Defense) {this.tps_Bonus_Defense = tps_Bonus_Defense;}
    public void setTps_Bonus_Intelligence(int tps_Bonus_Intelligence) {this.tps_Bonus_Intelligence = tps_Bonus_Intelligence;}
    public void setNb_Stat_Bonus_Attaque(int nb_Stat_Bonus_Attaque) {this.nb_Stat_Bonus_Attaque = nb_Stat_Bonus_Attaque;}
    public void setNb_Stat_Bonus_Defense(int nb_Stat_Bonus_Defense) {this.nb_Stat_Bonus_Defense = nb_Stat_Bonus_Defense;}
    public void setNb_Stat_Bonus_Intelligence(int nb_Stat_Bonus_Intelligence) {this.nb_Stat_Bonus_Intelligence = nb_Stat_Bonus_Intelligence;}
    public void setObject_Attaque(boolean object_Attaque) {this.object_Attaque = object_Attaque;}
    public void setObject_Protection(boolean object_Protection) {this.object_Protection = object_Protection;}
    public void setObject_Intelligence(boolean object_Intelligence) {this.object_Intelligence = object_Intelligence;}
    public void setObject_Esquive(boolean object_Esquive) {this.object_Esquive = object_Esquive;}
    public void setObject_Taux_Critique(boolean object_Taux_Critique) {this.object_Taux_Critique = object_Taux_Critique;}
    public void setStat_Object_Attaque(int stat_Object_Attaque) {this.stat_Object_Attaque = stat_Object_Attaque;}
    public void setStat_Object_Intelligence(int stat_Object_Intelligence) {this.stat_Object_Intelligence = stat_Object_Intelligence;}
    public void setStat_Object_Protection(int stat_Object_Protection) {this.stat_Object_Protection = stat_Object_Protection;}
    public void setScore(int score){this.score=score;}

    public void addscore(int scoreToAdd){this.score+=scoreToAdd;}

    public String affichage(){
        return getClasseName() +": HP : " + this.getHp() + ", ATTAQUE : " + this.getAttaque() + ", DEFENSE : " + this.getDefense() + ", ESQUIVE : " + this.getEsquive() + ", TAUX DE CRITIQUE : " + this.getTaux_Critique() + ", INTELLIGENCE : " + this.getIntelligence() + "\n";
    }

    public String affichageNb(){
        return getClasseName() +": 1 HP : " + this.getHpMax() + ", 2 ATTAQUE : " + this.getAttaque() + ", 3 DEFENSE : " + this.getDefense() + ", 4 ESQUIVE : " + this.getEsquive() + ", 5 TAUX DE CRITIQUE : " + this.getTaux_Critique() + ", 6 INTELLIGENCE : " + this.getIntelligence() + "\n";
    }

    @Override
    public int compareTo(Personnage other) {
        return Integer.compare(other.score, this.score);
    }

    public String toStringScorboard() {
        return nom + "," + score+","+classe;
    }

}
