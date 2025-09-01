package main;

public enum Classes {
    Archer(80,40,10,30,50,0),Chevalier(100,30,30,15,30,0),Mage(120,10,10,30,40,40),Voleur(80,20,15,50,30,0);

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
    
}

//nom(HP,ATTAQUE,DEFENSE,ESQUIVE,TAUX_CRITIQUE,INTELLIGENCE)