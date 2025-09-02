package main;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        System.out.println(System.getProperty("user.dir"));
        MenuAffichage.AffichageMenu();
        LoreAffichage.AffichageLore();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(Classes.affichage());
        
        System.out.println("Veuillez choisir une classe en rentrant son numéro");
        int nombre;
        Scanner scanner_Classe = new Scanner(System.in);
        int n = 0;
        do{
            nombre = scanner_Classe.nextInt();
            if (n>0) {System.out.println("Veuillez entré le numéro de la classe qui est entre 1 et 4");}
            n++;
        }while(nombre>4 || nombre<1);

        
        System.out.println("Comment voulez-vous vous appelez ?");
        Scanner scanner_Nom = new Scanner(System.in);
        String nom = "";
        nom = scanner_Nom.nextLine();
        scanner_Classe.close();
        scanner_Nom.close();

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

       

        Personnage boss1 = new Personnage("roger", "Archer");

        // afficher ascii boss1
        System.err.println("ici");
        Boss1Affichage.AffichageBoss();
        // afficher dialogue boss1
        System.err.println("here");
        Boss1Affichage.AffichageDialogueBoss();
        // clear
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        //afficher boss
        Boss1Affichage.AffichageBoss();

        // afficher perso

        while(boss1.getHp() != 0 || perso.getHp() != 0) {
        // afficher ascii combat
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
        break;
        // faire les dégats
        //clear le while
        }

    }
}


