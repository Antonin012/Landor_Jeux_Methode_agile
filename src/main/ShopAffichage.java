package main;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ShopAffichage {
        public static void AffichageShop() {
            try (BufferedReader br = new BufferedReader(new FileReader(System.getProperty("user.dir") + "/res/ascii-art/shop.txt"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }
            } catch (IOException e) {
                e.printStackTrace();
        }
    }
}
