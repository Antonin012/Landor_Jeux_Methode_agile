package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class AffichageleaderboardAscii {
        public static void Affichage() {
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/leaderboard.txt"))) {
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
        System.out.println();
    }
}
