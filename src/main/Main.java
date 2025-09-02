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
        Scanner scanner_Classe = new Scanner(System.in);
        int nombre;
        while (true) {
            if (scanner_Classe.hasNextInt()) {
                nombre = scanner_Classe.nextInt();
                if(nombre<5 && nombre>0){
                    break;
                } else {
                    System.out.println("Veuillez entré le numéro de la classe qui est entre 1 et 4");
                }
            } else {
                System.out.println("Veuillez entré le numéro de la classe qui est entre 1 et 4");
                scanner_Classe.next();
            }
        }

        System.out.println("Comment voulez-vous vous appelez ?");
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

       

        Personnage boss1 = new Personnage("roger", "Archer");

        // afficher ascii boss1
        Boss1Affichage.AffichageBoss();
        // afficher dialogue boss1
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

        while(boss1.getHp() > 0 && perso.getHp() > 0) {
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
            System.out.println("Les hp du boss : " + boss1.getHp());
            boss1.setHp(Math.toIntExact(boss1.getHp() - Compétences.attack(numberCompetence, perso.getAttaque(), boss1.getDefense())));
            System.out.println("Les hp du boss" + boss1.getHp());
            //clear le while
         }
         
         scanner_Classe.close();
        scanner_Nom.close();
    }
}


 