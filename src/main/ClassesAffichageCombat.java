package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ClassesAffichageCombat{
    public static void archer() {

        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/1.txt"))) {
            String line;
            //System.out.print("\033[H\033[2J");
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
        System.out.println();

        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/MenuCombatArcher.txt"))) {
            String line;
            //System.out.print("\033[H\033[2J");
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
    }

    public static void chevalier() {

        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/1.txt"))) {
            String line;
            //System.out.print("\033[H\033[2J");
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
        System.out.println();

        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/MenuCombatChevalier.txt"))) {
            String line;
            //System.out.print("\033[H\033[2J");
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
    }

    public static void mage() {

        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/1.txt"))) {
            String line;
            //System.out.print("\033[H\033[2J");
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
        System.out.println();

        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/MenuCombatMage.txt"))) {
            String line;
            //System.out.print("\033[H\033[2J");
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
    }

    public static void voleur() {

        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/1.txt"))) {
            String line;
            //System.out.print("\033[H\033[2J");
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
        System.out.println();
        
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/MenuCombatVoleur.txt"))) {
            String line;
            //System.out.print("\033[H\033[2J");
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
    }
}
