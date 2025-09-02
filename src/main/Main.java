package main;

import java.util.Scanner;

import javax.swing.plaf.metal.MetalBorders.ToolBarBorder;
import javax.tools.Tool;

public class Main {

    static int ARGENT_BASE = 50;
    static int XP_GAGNER = 51;
    public static void main(String[] args) {
        Toolbox.clearScreen();
        
        MenuAffichage.AffichageMenu();
        Toolbox.pressX();
        LoreAffichage.AffichageLore();

        System.out.print("Appuyer sur entrer pour continuer : ");

        Toolbox.pressEnter();

        System.out.println();
        System.out.println(Classes.affichage());
        
        System.out.print("Veuillez choisir une classe en rentrant son numéro : ");

        Scanner scanner_Classe = new Scanner(System.in);
        int nombre;
        while (true) {
            if (scanner_Classe.hasNextInt()) {
                nombre = scanner_Classe.nextInt();
                if(nombre<5 && nombre>0){
                    break;
                } else {
                    System.out.println();
                    System.out.print("Veuillez entrer le numéro de la classe qui est entre 1 et 4 : ");
                }
            } else {
                System.out.println();
                System.out.print("Veuillez entrer le numéro de la classe qui est entre 1 et 4 : ");
                scanner_Classe.next();
            }
        }

        System.out.println();
        System.out.print("Comment voulez-vous vous appelez ? : ");

        Scanner scanner_Nom = new Scanner(System.in);
        String nom = "";
        nom = scanner_Nom.nextLine();
        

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

        Personnage boss1 = new Personnage("roger", "Archer");

        // afficher ascii boss1
        Boss1Affichage.AffichageBoss();
        System.out.println();
        // afficher dialogue boss1
        Boss1Affichage.AffichageDialogueBoss();
        Toolbox.wait(4000);
        // clear

        Toolbox.clearScreen();

        //afficher boss
        
        
        // afficher perso
        
        while(boss1.getHp() > 0 && perso.getHp() > 0) {
            // afficher ascii combat
            
            Toolbox.clearScreen();
            
            System.out.println("HP : " + boss1.getHp());
            System.out.println();
            Boss1Affichage.AffichageBoss();
            
            switch (perso.getClasseName()) {
                case "Archer":
                ClassesAffichageCombat.archer();
                break;
                case "Chevalier":
                ClassesAffichageCombat.chevalier();
                break;
                case "Mage":
                ClassesAffichageCombat.mage();
                break;
                case "Voleur":
                ClassesAffichageCombat.voleur();
                break;
                default:
                break;
            }
            // ask joueur compétence
            Scanner scannerCompetence = new Scanner(System.in);
            int numberCompetence = 0;
            int n = 0;
            do{
                System.out.print("Choissisez une attaque : ");
                numberCompetence = scannerCompetence.nextInt();
                if (n>0) {System.out.println("Veuillez entrer un numéro qui est entre 1 et 4");}
                n++;
            }while(nombre>4 || nombre<1);
            
            // faire les dégats
            long damage = Compétences.attack(numberCompetence, perso.getAttaque(), boss1.getDefense(), boss1.getEsquive());
            
            
            boss1.setHp(Math.toIntExact(boss1.getHp() - damage));
            System.out.println("Vous avez fait " + damage + " points de dégat.");
            
            Toolbox.wait(3000);
            
        }
        
        perso.setGold(ARGENT_BASE);
        interlude(perso);

        perso.setXp(XP_GAGNER);
        if(changement_de_level(perso)){
            amelioration_de_stat(perso);
        }
        
        Toolbox.clearScreen();
        System.out.println("Bravo ! Vous venez de terminer le jeu");
        System.out.println();
        System.out.println("Aurevoir.");
    
        
        scanner_Classe.close();
        scanner_Nom.close();
        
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
        System.out.println("Tu actuellement cette répartition de points");
        System.out.println(perso.affichage());
        
        Scanner scanner_Stat = new Scanner(System.in);
        for(int i = 1 ; i<= nb_point_compentence; i++){
            System.out.println("Pour ton point de compétence numéro "+i+" quelle compétence veux-tu augmenter ?");
            int stat;
            //stat = scanner_Stat.nextInt();

            while (true) {
                if (scanner_Stat.hasNextInt()) {
                    stat = scanner_Stat.nextInt();
                    if(stat<7 && stat>0){
                        break;
                    } else {
                        System.out.println("Veuillez entré le numéro de la statistique");
                    }
                } else {
                    System.out.println("Veuillez entré le numéro de la statistique");
                    scanner_Stat.next();
                }
            }
            
            switch (stat) {
                case 1 ->  perso.setHpMax(perso.getHpMax()+1);
                case 2 ->  perso.setAttaque(perso.getAttaque()+1);
                case 3 ->  perso.setDefense(perso.getDefense()+1);
                case 4 ->  perso.setEsquive(perso.getEsquive()+1);
                case 5 ->  perso.setTaux_Critique(perso.getTaux_Critique()+1);
                case 6 ->  perso.setIntelligence(perso.getIntelligence()+1);
            }
            
        }   
        //scanner_Stat.close();


        
        System.out.println(perso.affichage());
    }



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
        System.out.println("voulez vous allez allez au shop ? si oui appuyer sur y sinon une autre touche");

        Scanner scanner_Shop = new Scanner(System.in);
        String caratere_shop = "";
        char a = scanner_Shop.next().charAt(0);

        if (a == 'y') {
            shop(perso);
        } else {
            System.out.println("Non ? Alors à l'aventure !");
        }
    }


    public static void shop(Personnage perso){
        ShopAffichage.AffichageShop();
        System.out.println("Que voulez acheter ?");
        System.out.println("1: petite potion de soins(25 de santé) ----> coût 15 golds");
        System.out.println("2: grande potion de soins(50 de santé) ----> coût 25 golds");

        int shop;
        Scanner scanner_Shop = new Scanner(System.in);
        while (true) {
            if (scanner_Shop.hasNextInt()) {
                shop = scanner_Shop.nextInt();
                if(shop<3 && shop>0){
                    break;
                } else {
                    System.out.println("Veuillez entré le numéro de l'objet que vous voulez acheter");
                }
            }
        }
            
        switch (shop) {
            case 1 :
                if (perso.getGold()>=15) {
                    perso.setGold(perso.getGold()-15);
                    if (perso.getHp()+25<=perso.getHpMax()) {
                        perso.setHp(perso.getHpMax());
                } else {
                    perso.setHp(perso.getHp()+25);
                }
            }
            break;
            case 2 :  
                if (perso.getGold()>=25) {
                    perso.setGold(perso.getGold()-15);
                    if (perso.getHp()+50<=perso.getHpMax()) {
                        perso.setHp(perso.getHpMax());
                } else {
                    perso.setHp(perso.getHp()+50);
                }
            }
            break;
        }        



    }

}