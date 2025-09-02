package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Boss1Affichage {
    public static void AffichageBoss() {
        System.out.println();
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/boss1.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

     public static void AffichageDialogueBoss() {
        try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/dialogue/Boss1.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
