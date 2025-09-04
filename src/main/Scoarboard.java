package main;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Scoarboard {

    
    public static void updateLeaderboard(Personnage personnage) {
        File file = new File(System.getProperty("user.dir") + File.separator+"res"+File.separator+"scoarboard"+File.separator+"data.csv");
        List<Personnage> leaderboard = new ArrayList<Personnage>();
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 3) {
                        String nom = parts[0];
                        int score = Integer.parseInt(parts[1]);
                        String classe=parts[2];
                        leaderboard.add(new Personnage(nom, classe,score));
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        // Ajouter ou mettre à jour le score du personnage
        boolean found = false;
        for (Personnage p : leaderboard) {
            if (p.getNom().equals(personnage.getNom())) {
                p.setScore(Math.max(p.get_Score(), personnage.get_Score())); // garde le meilleur score
                found = true;
                break;
            }
        }
        if (!found) {
            leaderboard.add(personnage);
        }

        //  Trier par score décroissant
        Collections.sort(leaderboard);

        // Écrire à nouveau le CSV
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(System.getProperty("user.dir") + File.separator+"res"+File.separator+"scoarboard"+File.separator+"data.csv"))) {
            for (Personnage p : leaderboard) {
                bw.write(p.toStringScorboard());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Leaderboard mis à jour !");
        leaderboard.forEach(System.out::println);
    }

    
    public static void afficherLeaderboard() {
        List<Personnage> leaderboard = new ArrayList<>();

        // Lecture du CSV
        File file = new File(System.getProperty("user.dir") + File.separator+"res"+File.separator+"scoarboard"+File.separator+"data.csv");
        if (file.exists()) {
            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(",");
                    if (parts.length == 3) {
                        leaderboard.add(new Personnage(parts[0],parts[2],Integer.parseInt(parts[1])));
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        AffichageleaderboardAscii.Affichage();
        for (Personnage p : leaderboard) {

            System.out.println(p.getNom()+" "+p.get_Score()+" "+p.getClasseName());
        }
    }
}
