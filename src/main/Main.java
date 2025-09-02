package main;


public class Main {
    public static void main(String[] args) {
        System.out.println(System.getProperty("user.dir"));
        MenuAffichage.AffichageMenu();
        LoreAffichage.AffichageLore();
        System.out.println("Veuillez choisir une classe en rentrant son nom en faisant attention a l'orthographe");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(Classes.affichage());
    }
}

