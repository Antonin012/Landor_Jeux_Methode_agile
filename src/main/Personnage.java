package main;


public class Personnage{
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

    private int gold;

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

    public String affichage(){
        return getClasseName() +": HP : " + this.getHp() + ", ATTAQUE : " + this.getAttaque() + ", DEFENSE : " + this.getDefense() + ", ESQUIVE : " + this.getEsquive() + ", TAUX DE CRITIQUE : " + this.getTaux_Critique() + ", INTELLIGENCE : " + this.getIntelligence() + "\n";
    }
}