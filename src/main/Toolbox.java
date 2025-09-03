package main;

import java.util.Scanner;

public class Toolbox {
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    public static void wait(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void pressX() {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();

        while (!input.equals("x")) {
            Toolbox.clearScreen();
            MenuAffichage.AffichageMenu();
            input = scanner.nextLine();
        }
    }

    public static void pressEnter() {
        System.out.print("Appuyer sur entrée pour continuer : ");

        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine();
        
        while (!input.equals("")) {
            Toolbox.clearScreen();
            LoreAffichage.AffichageLore();;
            input = scanner.nextLine();
        }
    }
}
