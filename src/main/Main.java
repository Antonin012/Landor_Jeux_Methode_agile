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
         
        Toolbox.clearScreen();
        System.out.println("Bravo ! Vous venez de terminer le jeu");
        System.out.println();
        System.out.println("Aurevoir.");
    
        scanner_Classe.close();
        scanner_Nom.close();
    }
}


 