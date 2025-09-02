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
        scanner_Classe.close();

        
        System.out.println("Comment voulez-vous vous appelez ?");
        Scanner scanner_Nom = new Scanner(System.in);
        String nom = "";
        nom = scanner_Nom.nextLine();
        scanner_Nom.close();
        
        System.out.println(nom +"\n"+nombre);
        

    }
}

