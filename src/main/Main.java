package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.NoSuchElementException;
import java.util.Scanner;

import javax.swing.plaf.metal.MetalBorders.ToolBarBorder;
import javax.tools.Tool;

import sun.misc.Signal;
import sun.misc.SignalHandler;
public class Main {
    static int ARGENT_BASE = 50;
    static int XP_GAGNER = 51;
    
    // Création des équipements

        public static Equipement epee_en_bois = new Equipement("epee_en_bois", 15);
        public static Equipement epee_en_fer = new Equipement("epee_en_fer", 25);
        public static Equipement Armure_en_cuir = new Equipement("Armure_en_cuir", 15);
        public static Equipement Armure_en_plaque = new Equipement("Armure_en_plaque", 25);
        public static Equipement Livre_Ancien = new Equipement("Livre_Ancien", 15);
        public static Equipement Grimoire_Antique = new Equipement("Grimoire_Antique", 25);
        public static Equipement Equipement_d_étirement = new Equipement("Equipement_d_étirement", 15);
        public static Equipement Equipement_de_précision = new Equipement("Equipement_de_précision", 15);

        public static HashMap<String,Equipement> magasinItems = new HashMap<>();

        static {
            magasinItems.put("epee_en_bois", epee_en_bois);
            magasinItems.put("epee_en_fer", epee_en_fer);
            magasinItems.put("Armure_en_cuir", Armure_en_cuir);
            magasinItems.put("Armure_en_plaque", Armure_en_plaque);
            magasinItems.put("Livre_Ancien", Livre_Ancien);
            magasinItems.put("Grimoire_Antique", Grimoire_Antique);
            magasinItems.put("Equipement_d_étirement", Equipement_d_étirement);
            magasinItems.put("Equipement_de_précision", Equipement_de_précision);
        }

    public static void main(String[] args) {

    

        Signal.handle(new Signal("INT"), new SignalHandler() {
            @Override
            public void handle(Signal sig) {
                System.out.println("🚫 Ctrl+C ignoré !");
                // ici tu peux choisir d'arrêter proprement ou ignorer
            }
        });
        
        Signal.handle(new Signal("TSTP"), new SignalHandler() {
            @Override
            public void handle(Signal sig) {
                //System.out.println("🚫 Ctrl+Z ignoré !");
            }
        });

        while (true) {
        Toolbox.clearScreen();
        
        MenuAffichage.AffichageMenu();
        Toolbox.pressX();
        LoreAffichage.AffichageLore();

        Toolbox.pressEnter();

        Toolbox.clearScreen();

        System.out.println();
        System.out.println(Classes.affichage());
        
        System.out.print("Veuillez choisir une classe en rentrant son numéro : ");

        Scanner scanner_Classe = new Scanner(System.in);
        int nombre=1;
        System.out.println("Classe par défaut : Archer");
        while (true) {
            System.out.print("Veuillez choisir une classe en rentrant son numéro : ");
            if (scanner_Classe.hasNextInt()) {
                nombre = scanner_Classe.nextInt();
                if(nombre<5 && nombre>0){
                    break;
                } else {
                    System.out.println("Veuillez entrer le numéro de la classe qui est entre 1 et 4 : ");
                }
            }else if (scanner_Classe.hasNext()) {
                System.out.println("Erreur : ce n'est pas un entier");
                scanner_Classe.next();
            }else {
                System.out.println("Fin de saisie détecté : Archer choisi par défaut");
                break;
            }
        }

        System.out.println();
        System.out.print("Comment voulez-vous vous appelez ? : ");

        Scanner scanner_Nom = new Scanner(System.in);
        String nom = "";
        try {
            nom=scanner_Nom.nextLine();
        } catch (NoSuchElementException e) {
           System.err.println("pas de ligne");
        }
        

        Personnage perso = new Personnage(nom,"Archer");
        
        switch (nombre) {
            case 1:
                perso = new Personnage(nom,"Archer");
                break;
            case 2:
                perso = new Personnage(nom,"Chevalier");
                break;
            case 3:
                perso = new Personnage(nom,"Mage");
                break;
            case 4:
                perso = new Personnage(nom,"Voleur");
                break;
        }

        Toolbox.clearScreen();
       System.out.println();
       System.out.println("C'est parti !");
       System.out.println();
       Toolbox.clearScreen();

        Personnage boss1 = new Personnage("boss1", "Boss1");
        Personnage boss2 = new Personnage("boss2", "Boss2");
        Personnage boss3 = new Personnage("boss3", "Boss3");
        Personnage boss4 = new Personnage("boss4", "Boss4");
        Personnage boss5 = new Personnage("boss5", "Boss5");

       
        MonstreAttack.combatBoss1(boss1, perso);
        
        if (perso.getHp() <= 0) {
            Main.game_over(perso);
        }

        Toolbox.clearScreen();
        Compétences.resetdef(perso);
        perso.setGold(ARGENT_BASE);
        perso.setXp(XP_GAGNER);
        if(changement_de_level(perso)){
        amelioration_de_stat(perso);
        }
        interlude(perso);
        
        MonstreAttack.combatBoss2(boss2, perso);
        if (perso.getHp() <= 0) {
            Main.game_over(perso);
        }

        Toolbox.clearScreen();
        Compétences.resetdef(perso);
        perso.setGold(ARGENT_BASE);
        perso.setXp(XP_GAGNER);
        if(changement_de_level(perso)){
                amelioration_de_stat(perso);
        }
        interlude(perso);

        MonstreAttack.combatBoss3(boss3, perso);
        if (perso.getHp() <= 0) {
            Main.game_over(perso);
        }
        Toolbox.clearScreen();
        Compétences.resetdef(perso);
        perso.setGold(ARGENT_BASE);
        perso.setXp(XP_GAGNER);
        if(changement_de_level(perso)){
                amelioration_de_stat(perso);
        }
        interlude(perso);

        MonstreAttack.combatBoss4(boss4, perso);
        if (perso.getHp() <= 0) {
            Main.game_over(perso);
        }
        Toolbox.clearScreen();
        Compétences.resetdef(perso);
        perso.setGold(ARGENT_BASE);
        perso.setXp(XP_GAGNER);
        if(changement_de_level(perso)){
                amelioration_de_stat(perso);
        }
        interlude(perso);

        MonstreAttack.combatBoss5(boss5, perso);
        if (perso.getHp() <= 0) {
            Main.game_over(perso);
        }
        Toolbox.clearScreen();
        Compétences.resetdef(perso);
        perso.setGold(ARGENT_BASE);
        perso.setXp(XP_GAGNER);
        if(changement_de_level(perso)){
                amelioration_de_stat(perso);
        }
        interlude(perso);



        Toolbox.clearScreen();
        System.out.println("Bravo ! Vous venez de terminer le jeu");
        System.out.println();
        System.out.println("Aurevoir.");
    
        
        scanner_Classe.close();
        scanner_Nom.close();
        
    }

}

    public static void game_over(Personnage perso) {
        Scoarboard.updateLeaderboard(perso);
        Toolbox.clearScreen();
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/gameover.txt"))) {
            String line;
           // System.out.print("\033[H\033[2J");
            while ((line = br.readLine()) != null) {
                System.out.println(line);   // affiche la ligne
                try {
                    Thread.sleep(50);      // délai 100 ms avant la ligne suivante
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        Scoarboard.afficherLeaderboard();
        System.exit(0);
    }
    
    public static void amelioration_de_stat(Personnage perso){
        System.out.println("Tu vas pouvoir améliorer une de tes statistique afin de devenir plus fort !!");
        int nb_point_compentence = 0;
        switch (perso.getLevel()) {
            case 1,2,3,4,5 -> nb_point_compentence = 2;
            case 6,7,8,9,10 -> nb_point_compentence = 4;
            case 11,12,13,14,15 -> nb_point_compentence = 6;
            case 16,17,18,19,20 -> nb_point_compentence = 8;
        }
        System.out.println("Vu que tu viens de passer "+perso.getLevel()+" tu as le droit à "+nb_point_compentence+" point de compétence");
        System.out.println("Tu peux choisir la ou les statistique a augmenter");
        System.out.println("Tu as actuellement cette répartition de points : ");
        System.out.println(perso.affichageNb());
        
        int stat=1;
        Scanner scanner_Stat = new Scanner(System.in);
        for(int i = 1 ; i<= nb_point_compentence; i++){
            System.out.println("Pour ton point de compétence numéro "+i+", quelle compétence veux-tu augmenter ?");
            //stat = scanner_Stat.nextInt();

            while (true) {
                if (scanner_Stat.hasNextInt()) {
                    stat = scanner_Stat.nextInt();
                    if(stat<7 && stat>0){
                        break;
                    } else {
                        System.out.println("Veuillez entrer le numéro de la statistique");
                    }
                }else if(scanner_Stat.hasNext()){
                    System.out.println("Erreur : ce n'est pas un entier");
                    scanner_Stat.next();
                } else {
                    System.out.println("Fin de saisie détecté : stat n°1 choisi par défaut");
                    break;
                }
            }
        
            
            switch (stat) {
                case 1 ->  perso.setHpMax(perso.getHpMax()+5);
                case 2 ->  perso.setAttaque(perso.getAttaque()+5);
                case 3 ->  perso.setDefense(perso.getDefense()+5);
                case 4 ->  perso.setEsquive(perso.getEsquive()+5);
                case 5 ->  perso.setTaux_Critique(perso.getTaux_Critique()+5);
                case 6 ->  perso.setIntelligence(perso.getIntelligence()+5);
            }
            System.out.println(perso.affichageNb());
        }
    }   
        //scanner_Stat.close();



    public static boolean changement_de_level(Personnage perso){
        if (perso.getXp()>=perso.getXpmax()) {
            perso.setLevel(1+perso.getLevel());
            System.out.println("Bravo tu viens de passer un niveau tu es maintenant niveau "+ perso.getLevel());
            System.out.println("Tu as recu 20 gold en bonus pour ton passage de niveau");
            perso.setGold(perso.getGold()+20);
            return true;
        } else {
            return false;
        }
    }

    public static void interlude(Personnage perso){
        System.out.println("voulez vous allez au shop ? si oui appuyer sur y puis sur entrée sinon une autre touche (puis entrée)");

        Scanner scanner_Shop = new Scanner(System.in);
        String caratere_shop = "";
        try {
            char a = scanner_Shop.next().charAt(0);
             if (a == 'y') {
                shop_Menu(perso);
            }
        } catch (NoSuchElementException e) {
            System.out.println("Non ? Alors à l'aventure !");
        }
    }


    public static void shop_Menu(Personnage perso){
        ShopAffichage.AffichageShop();
        
        System.out.println("Bienvenue dans le shop aventurier !");
        System.out.println("Que voulez vous acheter ?");
        System.out.println("1: Equipement (amelioration de statistique permanente)");
        System.out.println("2: Potion (soin ou amélioration de statistique temporaire 3 combats)");
        System.out.println("3: Retour à l'aventure");
        
        int shop=3;
        Scanner scanner_Shop = new Scanner(System.in);
        while (true) {
            if (scanner_Shop.hasNextInt()) {
                shop = scanner_Shop.nextInt();
                if(shop<4 && shop>0){
                    break;
                } else {
                    System.out.println("Veuillez entrer le numéro de l'option que vous voulez choisir");
                }
                }else if(scanner_Shop.hasNext()){
                    System.out.println("Erreur : ce n'est pas un entier");
                    scanner_Shop.next();
                }else {
                    System.out.println("Fin de saisie détecté : Retour");
                    break;
                }
            
        }    

        switch (shop) {
            case 1 :
                shop_Equipement(perso);
            break;
            case 2 :
                shop_Potion(perso);
            break;
            case 3 :
                System.out.println("A l'aventure !");
            break;
        }


    }

    public static void shop_Potion(Personnage perso){

        System.out.print("Vous avez " + perso.getGold() + " golds et ces statistiques :"+ perso.affichageNb());
        System.out.println("Que voulez acheter ?");
        System.out.println("1: petite potion de soins(25 de santé) ----> coût 15 golds");
        System.out.println("2: grande potion de soins(50 de santé) ----> coût 25 golds");
        System.out.println("3: potion de Force(Augente de 40 l'attaque) ----> coût 20 golds");
        System.out.println("4: potion de Defensee(Augente de 40 la defense) ----> coût 20 golds");
        System.out.println("5: potion d'intelligence(Augente de 40 l'intelligence) ----> coût 20 golds");
        System.out.println("6: retour dans le choix du shop");

        int shop_Potion=6;
        Scanner scanner_Shop_Potion = new Scanner(System.in);
        while (true) {
            if (scanner_Shop_Potion.hasNextInt()) {
                shop_Potion = scanner_Shop_Potion.nextInt();
                if(shop_Potion<7 && shop_Potion>0){
                    break;
                } else {
                    System.out.println("Veuillez entrer le numéro de l'objet que vous voulez acheter");
                }
            }else if (scanner_Shop_Potion.hasNext()){
                System.out.println("Erreur : ce n'est pas un entier");
                scanner_Shop_Potion.next();
            }else {
            System.out.println("Fin de saisie détecté : Retour au shop");
            break;
            }
        }
            
        switch (shop_Potion) {
            case 1 :
                if (perso.getGold()>=15) {
                    perso.setGold(perso.getGold()-15);
                    if (perso.getHp()+25>=perso.getHpMax()) {
                        perso.setHp(perso.getHpMax());
                } else {
                    perso.setHp(perso.getHp()+25);
                }
                perso.affichage();
                shop_Potion(perso);

            }
            break;
            case 2 :  
                if (perso.getGold()>=25) {
                    perso.setGold(perso.getGold()-15);
                    if (perso.getHp()+50>=perso.getHpMax()) {
                        perso.setHp(perso.getHpMax());
                } else {
                    perso.setHp(perso.getHp()+50);
                }
                perso.affichage();
                shop_Potion(perso);

            }
            break;
            case 3 :  
                if (perso.getGold()>=20) {
                    perso.setGold(perso.getGold()-20);
                    perso.setNb_Stat_Bonus_Attaque(40);
                    perso.setAttaque(perso.getAttaque()+40);
                    perso.setTps_Bonus_Attaque(3);
                    perso.affichage();
                    shop_Potion(perso);

                }
            break;
            case 4 :  
                if (perso.getGold()>=20) {
                    perso.setGold(perso.getGold()-20);
                    perso.setNb_Stat_Bonus_Defense(40);
                    perso.setDefense(perso.getDefense()+40);
                    perso.setTps_Bonus_Defense(3);
                    perso.affichage();
                    shop_Potion(perso);

                }
            break;
            case 5 :  
                if (perso.getGold()>=20) {
                    perso.setGold(perso.getGold()-20);
                    perso.setNb_Stat_Bonus_Intelligence(40);
                    perso.setIntelligence(perso.getIntelligence()+40);
                    perso.setTps_Bonus_Intelligence(3);
                    perso.affichage();
                    shop_Potion(perso);

                }
            break;
            case 6 :
                shop_Menu(perso);
            break;
            
        }
    }

    public static void shop_Equipement(Personnage perso){
        System.out.print("Vous avez " + perso.getGold() + " golds et ces statistiques :"+ perso.affichage());
        System.out.println("Que voulez acheter ?");
        System.out.println("1: Epée en bois(augmente de 15 l'attaque) ----> coût 20 golds");
        System.out.println("2: Epée en fer(augmente de 25 l'attaque) ----> coût 30 golds");
        System.out.println("3: Armure en cuir(augmente de 15 la defense) ----> coût 20 golds");
        System.out.println("4: Armure en plaque(augmente de 25 la defense) ----> coût 30 golds");
        System.out.println("5: Livre Ancien(augmente de 15 l'intellignece) ----> coût 20 golds");
        System.out.println("6: Grimoire Antique(augmente de 25 l'intellignece) ----> coût 30 golds");
        System.out.println("7: Equipement d'étirement(augmente de 15 l'esquive) ----> coût 25 golds");
        System.out.println("8: Equipement de précision(augmente de 15 le Taux de Critique) ----> coût 25 golds");
        System.out.println("9: Retour dans le choix du shop");

       int shop_Equipement=9;
        Scanner scanner_Shop_Equipement = new Scanner(System.in);
        while (true) {
            if (scanner_Shop_Equipement.hasNextInt()) {
                shop_Equipement = scanner_Shop_Equipement.nextInt();
                if(shop_Equipement<10 && shop_Equipement>0){
                    break;
                } else {
                    System.out.println("Veuillez entrer le numéro de l'objet que vous voulez acheter");
                }
            }else if(scanner_Shop_Equipement.hasNext()){
                System.out.println("Erreur : ce n'est pas un entier");
                scanner_Shop_Equipement.next();
            }else {
            System.out.println("Fin de saisie détecté : Retour au shop");
            break;
            }
        }
        switch (shop_Equipement) {
            case 1:
                if (perso.getGold()>=15) {
                    perso.setGold(perso.getGold()-15);
                    if (perso.getobject_Attaque()) {
                        if (perso.getStat_Object_Attaque()==Main.magasinItems.get("epee_en_bois").getValue()) {
                            System.out.println("Tu as déjà un objet d'attaque qui augmente l'attaque de 15");
                        } else {
                            int new_attaque=perso.getAttaque()+Main.magasinItems.get("epee_en_bois").getValue();
                            System.out.println("Tu viens de gagner en attaque en passant de "+ perso.getAttaque() + " à " + new_attaque);
                            perso.setAttaque(new_attaque);
                        }
                    } else {
                        perso.setAttaque(perso.getAttaque()+Main.magasinItems.get("epee_en_bois").getValue());
                        perso.setStat_Object_Attaque(Main.magasinItems.get("epee_en_bois").getValue());
                        perso.setObject_Attaque(true);
                    }
                    perso.affichage();
                    shop_Equipement(perso);
                }
            break;
            case 2:
                if (perso.getGold()>=30) {
                    perso.setGold(perso.getGold()-30);
                    if (perso.getobject_Attaque()) {
                        if (perso.getStat_Object_Attaque()==Main.magasinItems.get("epee_en_fer").getValue()) {
                            System.out.println("Tu as déjà un objet d'attaque qui augmente l'attaque de 25");
                        } else {
                            int new_attaque=perso.getAttaque()+(Main.magasinItems.get("epee_en_fer").getValue()-Main.magasinItems.get("epee_en_bois").getValue());
                            System.out.println("Tu viens de gagner en attaque en passant de "+ perso.getAttaque() + " à " + new_attaque);
                            perso.setAttaque(new_attaque);

                        }
                    } else {
                        perso.setAttaque(perso.getAttaque()+Main.magasinItems.get("epee_en_fer").getValue());
                        perso.setStat_Object_Attaque(Main.magasinItems.get("epee_en_fer").getValue());
                        perso.setObject_Attaque(true);
                    }
                    perso.affichage();
                    shop_Equipement(perso);
                }
            break;
            case 3:
                if (perso.getGold()>=20) {
                    perso.setGold(perso.getGold()-20);
                    if (perso.getobject_Protection()) {
                        if (perso.getStat_Object_Protection()==Main.magasinItems.get("Armure_en_cuir").getValue()) {
                            System.out.println("Tu as déjà un objet de defense qui augmente la defense de 15");
                        } else {
                            int new_attaque=perso.getDefense()+Main.magasinItems.get("Armure_en_cuir").getValue();
                            System.out.println("Tu viens de gagner en defense en passant de "+ perso.getDefense() + " à " + new_attaque);
                            perso.setDefense(new_attaque);
                        }
                    } else {
                        perso.setDefense(perso.getDefense()+Main.magasinItems.get("Armure_en_cuir").getValue());
                        perso.setStat_Object_Protection(Main.magasinItems.get("Armure_en_cuir").getValue());
                        perso.setObject_Protection(true);
                    }
                    perso.affichage();
                    shop_Equipement(perso);
                }
            break;
            case 4:
                if (perso.getGold()>=30) {
                    perso.setGold(perso.getGold()-30);
                    if (perso.getobject_Protection()) {
                        if (perso.getStat_Object_Protection()==Main.magasinItems.get("Armure_en_plaque").getValue()) {
                            System.out.println("Tu as déjà un objet de defense qui augmente la defense de 25");
                        } else {
                            int new_attaque=perso.getDefense()+(Main.magasinItems.get("Armure_en_plaque").getValue()-Main.magasinItems.get("Armure_en_cuir").getValue());
                            System.out.println("Tu viens de gagner en defense en passant de "+ perso.getDefense() + " à " + new_attaque);
                            perso.setDefense(new_attaque);
                        }
                    } else {
                        perso.setDefense(perso.getDefense()+Main.magasinItems.get("Armure_en_plaque").getValue());
                        perso.setStat_Object_Protection(Main.magasinItems.get("Armure_en_plaque").getValue());
                        perso.setObject_Protection(true);
                    }
                    perso.affichage();
                    shop_Equipement(perso);
                }
            break;
            case 5:
                if (perso.getGold()>=20) {
                    perso.setGold(perso.getGold()-20);
                    if (perso.getobject_Intelligence()) {
                        if (perso.getStat_Object_Intelligence()==Main.magasinItems.get("Livre_Ancien").getValue()) {
                            System.out.println("Tu as déjà un objet d'intelligence qui augmente l'intelligence de 15");
                        } else {
                            int new_attaque=perso.getIntelligence()+Main.magasinItems.get("Livre_Ancien").getValue();
                            System.out.println("Tu viens de gagner en intelligence en passant de "+ perso.getIntelligence() + " à " + new_attaque);
                            perso.setIntelligence(new_attaque);
                        }
                    } else {
                        perso.setIntelligence(perso.getIntelligence()+Main.magasinItems.get("Livre_Ancien").getValue());
                        perso.setStat_Object_Intelligence(Main.magasinItems.get("Livre_Ancien").getValue());
                        perso.setObject_Intelligence(true);
                    }
                    perso.affichage();
                    shop_Equipement(perso);
                }
            break;
            case 6:
                if (perso.getGold()>=30) {
                    perso.setGold(perso.getGold()-30);
                    if (perso.getobject_Intelligence()) {
                        if (perso.getStat_Object_Intelligence()==Main.magasinItems.get("Grimoire_Antique").getValue()) {
                            System.out.println("Tu as déjà un objet d'intelligence qui augmente l'intelligence de 25");
                        } else {
                            int new_attaque=perso.getIntelligence()+(Main.magasinItems.get("Grimoire_Antique").getValue()-Main.magasinItems.get("Livre_Ancien").getValue());
                            System.out.println("Tu viens de gagner en intelligence en passant de "+ perso.getIntelligence() + " à " + new_attaque);
                            perso.setIntelligence(new_attaque);
                        }
                    } else {
                        perso.setIntelligence(perso.getIntelligence()+Main.magasinItems.get("Grimoire_Antique").getValue());
                        perso.setStat_Object_Intelligence(Main.magasinItems.get("Grimoire_Antique").getValue());
                        perso.setObject_Intelligence(true);
                    }
                    perso.affichage();
                    shop_Equipement(perso);
                }
            break;
            case 7:
                if (perso.getGold()>=25) {
                    perso.setGold(perso.getGold()-25);
                    if (perso.getobject_Esquive()) {
                        System.out.println("Tu as deja un object qui augmente l'esquive de 15");
                    } else {
                        System.out.println("Tu viens de gagner en esquive en passant de "+ perso.getEsquive() + " à " + Main.magasinItems.get("Equipement_d_étirement").getValue());
                        perso.setEsquive(perso.getEsquive()+Main.magasinItems.get("Equipement_d_étirement").getValue());
                        perso.setStat_Object_Protection(Main.magasinItems.get("Equipement_d_étirement").getValue());
                        perso.setObject_Esquive(true);
                    }
                    perso.affichage();
                    shop_Equipement(perso);
                }
            break;
            case 8:
                if (perso.getGold()>=25) {
                    perso.setGold(perso.getGold()-25);
                    if (perso.getobject_Taux_Critique()) {
                        System.out.println("Tu as deja un object qui augmente le Taux de critique de 15");
                    } else {
                        System.out.println("Tu viens de gagner en Taux de critique en passant de "+ perso.getTaux_Critique() + " à " + Main.magasinItems.get("Equipement_de_précision").getValue());
                        perso.setTaux_Critique(perso.getTaux_Critique()+Main.magasinItems.get("Equipement_de_précision").getValue());
                        perso.setStat_Object_Protection(Main.magasinItems.get("Equipement_de_précision").getValue());
                        perso.setObject_Taux_Critique(true);
                    }
                    perso.affichage();
                    shop_Equipement(perso);
                }
            break;
            case 9:
                shop_Menu(perso);
            break;
        }
    }


    public static void fin_Bonus_Stat(Personnage perso){
        if (perso.getTps_Bonus_Attaque()>0) {
            perso.setTps_Bonus_Attaque(perso.getTps_Bonus_Attaque()-1);
            if (perso.getTps_Bonus_Attaque()==0) {
                perso.setAttaque(perso.getAttaque()-perso.getNb_Stat_Bonus_Attaque());
                perso.setNb_Stat_Bonus_Attaque(0);
            }
            perso.affichage();
        }
        if (perso.getTps_Bonus_Defense()>0) {
            perso.setTps_Bonus_Defense(perso.getTps_Bonus_Defense()-1);
            if (perso.getTps_Bonus_Defense()==0) {
                perso.setDefense(perso.getDefense()-perso.getNb_Stat_Bonus_Defense());
                perso.setNb_Stat_Bonus_Defense(0);
            }
            perso.affichage();
        }
        if (perso.getTps_Bonus_Intelligence()>0) {
            perso.setTps_Bonus_Intelligence(perso.getTps_Bonus_Intelligence()-1);
            if (perso.getTps_Bonus_Intelligence()==0) {
                perso.setIntelligence(perso.getIntelligence()-perso.getNb_Stat_Bonus_Intelligence());
                perso.setNb_Stat_Bonus_Intelligence(0);
            }
            perso.affichage();
        }
    }

}