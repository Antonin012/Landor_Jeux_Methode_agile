
public class Personnage{
    private static String nom;
    private int Hp;
    private int Attaque;
    private int Defense;
    private int Esquive;
    private int Taux_Critique;
    private int Intelligence;

    public Personnage(String nom,String classe){
        Personnage.nom = nom;
        this.Hp = Classes.valueOf(classe).getHP();
        this.Attaque = Classes.valueOf(classe).getATTAQUE();
        this.Defense = Classes.valueOf(classe).getDEFENSE();
        this.Esquive = Classes.valueOf(classe).getESQUIVE();
        this.Taux_Critique = Classes.valueOf(classe).getTAUX_CRITIQUE();
        this.Intelligence = Classes.valueOf(classe).getINTELLIGENCE();
    }
    
    public int getAttaque() {
        return Attaque;
    }
    public int getDefense() {
        return Defense;
    }
    public int getEsquive() {
        return Esquive;
    }
    public int getHp() {
        return Hp;
    }
    public int getIntelligence() {
        return Intelligence;
    }
    public static String getNom() {
        return nom;
    }
    public int getTaux_Critique() {
        return Taux_Critique;
    }
}