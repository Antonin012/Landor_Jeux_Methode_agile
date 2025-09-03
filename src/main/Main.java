package main;

import java.util.Scanner;

import javax.swing.plaf.metal.MetalBorders.ToolBarBorder;
import javax.tools.Tool;
public class Main {
    public static void main(String[] args) {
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
        Toolbox.wait(2500);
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

            AffichageMenuCombat.Affichage();
            
            int choiceCombatMenu = 0;
            Scanner scanner = new Scanner(System.in);
            choiceCombatMenu = scanner.nextInt();
            
            Toolbox.clearScreen();
            
            System.out.println("HP : " + boss1.getHp());
            System.out.println();
            Boss1Affichage.AffichageBoss();

            switch (choiceCombatMenu) {
                case 1:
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
                    
                    long damage = 0;
                    // faire les dégats
                    switch (numberCompetence) {
                        case 1, 2:
                            damage = Compétences.attack(numberCompetence, perso.getAttaque(), boss1.getDefense(), boss1.getEsquive());
                            boss1.setHp(Math.toIntExact(boss1.getHp() - damage));
                            System.out.println("Vous avez fait " + damage + " points de dégat.");
                            break;
                        case 3 :
                            Compétences.defenseUp(perso);
                            System.out.println("Vous augmentez vous défense de 5 points.");
                        case 4:
                            break;
                        case 5:
                            boss1.setHp(0);
                            break;
                        default:
                            break;
                    }

                    
                    
                    
                    
                    
                    Toolbox.wait(3000);
                    break;
                case 2:
                    System.out.println("Potions");
                    break;
                case 3:
                    System.exit(0);
                }
            

            
        }
        Toolbox.clearScreen();

        Compétences.resetdef(perso);

        perso.setXp(51);
        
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
            int ancienLevel = perso.getLevel();
            perso.setLevel(1+ancienLevel);
            System.out.println("Bravo tu viens de passer un niveau tu es maintenant niveau "+ perso.getLevel());
            return true;
        } else {
            return false;
        }
    }
}