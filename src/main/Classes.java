public enum Classes {
    Archer(0,0,0,0,0,0),Chevalier(0,0,0,0,0,0),Mage(0,0,0,0,0,0),Voleur(0,0,0,0,0,0);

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